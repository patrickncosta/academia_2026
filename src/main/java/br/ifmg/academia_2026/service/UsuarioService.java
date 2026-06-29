package br.ifmg.academia_2026.service;

import br.ifmg.academia_2026.dto.UsuarioRequestDTO;
import br.ifmg.academia_2026.dto.UsuarioResponseDTO;
import br.ifmg.academia_2026.entities.Role;
import br.ifmg.academia_2026.entities.Usuario;
import br.ifmg.academia_2026.repositories.RoleRepository;
import br.ifmg.academia_2026.repositories.UsuarioRepository;
import br.ifmg.academia_2026.resources.UsuarioResource;
import br.ifmg.academia_2026.service.exception.EmailJaCadastrado;
import br.ifmg.academia_2026.service.exception.ErroNoBancoDeDados;
import br.ifmg.academia_2026.service.exception.NegocioException;
import br.ifmg.academia_2026.service.exception.RegistroNaoEncontrado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> findAll(Pageable pageable) {
        Page<Usuario> usuarios = usuarioRepository.findAll(pageable);
        return usuarios.map(usuario -> addLinks(new UsuarioResponseDTO(usuario)));
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO findById(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontrado("Usuario nao encontrado"));
        return addLinks(new UsuarioResponseDTO(usuario));
    }

    @Transactional
    public UsuarioResponseDTO insert(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new EmailJaCadastrado("Email ja cadastrado");
        }

        Usuario entity = new Usuario();
        copyDtoToEntity(dto, entity);
        entity.setSenha(passwordEncoder.encode(dto.getSenha()));

        Usuario novo = usuarioRepository.save(entity);
        return addLinks(new UsuarioResponseDTO(novo));
    }

    @Transactional
    public UsuarioResponseDTO update(Long id, UsuarioRequestDTO dto) {
        Usuario entity = usuarioRepository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontrado("Usuario nao encontrado para ser alterado"));

        Optional<Usuario> emailOwner = usuarioRepository.findByEmail(dto.getEmail());
        if (emailOwner.isPresent() && !emailOwner.get().getId().equals(id)) {
            throw new EmailJaCadastrado("Email ja cadastrado");
        }

        copyDtoToEntity(dto, entity);
        if (dto.getSenha() != null && !dto.getSenha().isBlank()) {
            entity.setSenha(passwordEncoder.encode(dto.getSenha()));
        }

        entity = usuarioRepository.save(entity);
        return addLinks(new UsuarioResponseDTO(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RegistroNaoEncontrado("Usuario nao encontrado ao tentar ser excluido");
        }

        try {
            usuarioRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ErroNoBancoDeDados(e.getMessage());
        }
    }

    private void copyDtoToEntity(UsuarioRequestDTO dto, Usuario entity) {
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());

        entity.getPerfis().clear();
        Role role = roleRepository.findByNome(normalizarRole(dto.getRole()));
        if (role == null) {
            throw new RegistroNaoEncontrado("Perfil nao encontrado");
        }
        entity.addRole(role);
    }

    private String normalizarRole(String role) {
        String normalized = role.trim().toUpperCase();
        if (!normalized.startsWith("ROLE_")) {
            normalized = "ROLE_" + normalized;
        }

        if (!normalized.equals("ROLE_ADMIN")
                && !normalized.equals("ROLE_PROFESSOR")
                && !normalized.equals("ROLE_RECEPCIONISTA")) {
            throw new NegocioException("Role invalida. Use ADMIN, PROFESSOR ou RECEPCIONISTA");
        }
        return normalized;
    }

    private UsuarioResponseDTO addLinks(UsuarioResponseDTO dto) {
        return dto
                .add(linkTo(methodOn(UsuarioResource.class).usuario(dto.getId())).withSelfRel())
                .add(linkTo(methodOn(UsuarioResource.class).usuarios(Pageable.unpaged())).withRel("todos os usuarios"))
                .add(linkTo(methodOn(UsuarioResource.class).update(dto.getId(), null)).withRel("atualizar usuario"))
                .add(linkTo(methodOn(UsuarioResource.class).delete(dto.getId())).withRel("apagar usuario"));
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return usuarioRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
    }
}
