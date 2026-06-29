package br.ifmg.academia_2026.service;

import br.ifmg.academia_2026.dto.LoginRequestDTO;
import br.ifmg.academia_2026.dto.LoginResponseDTO;
import br.ifmg.academia_2026.dto.UsuarioRequestDTO;
import br.ifmg.academia_2026.dto.UsuarioResponseDTO;
import br.ifmg.academia_2026.entities.Usuario;
import br.ifmg.academia_2026.repositories.UsuarioRepository;
import br.ifmg.academia_2026.security.JwtService;
import br.ifmg.academia_2026.service.exception.RegistroNaoEncontrado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public UsuarioResponseDTO register(UsuarioRequestDTO dto) {
        return usuarioService.insert(dto);
    }

    @Transactional(readOnly = true)
    public LoginResponseDTO login(LoginRequestDTO dto) {
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getSenha());
        authenticationManager.authenticate(authenticationToken);

        Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RegistroNaoEncontrado("Usuario nao encontrado"));

        return jwtService.generateToken(usuario);
    }
}
