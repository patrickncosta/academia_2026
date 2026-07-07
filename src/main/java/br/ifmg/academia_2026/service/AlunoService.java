package br.ifmg.academia_2026.service;

import br.ifmg.academia_2026.constants.StatusAluno;
import br.ifmg.academia_2026.dto.AlunoRequestDTO;
import br.ifmg.academia_2026.dto.AlunoResponseDTO;
import br.ifmg.academia_2026.entities.Aluno;
import br.ifmg.academia_2026.repositories.AlunoRepository;
import br.ifmg.academia_2026.resources.AlunoResource;
import br.ifmg.academia_2026.resources.MatriculaResource;
import br.ifmg.academia_2026.resources.TreinoResource;
import br.ifmg.academia_2026.service.exception.CpfJaCadastrado;
import br.ifmg.academia_2026.service.exception.ErroNoBancoDeDados;
import br.ifmg.academia_2026.service.exception.RegistroNaoEncontrado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Transactional(readOnly = true)
    public Page<AlunoResponseDTO> findAll(Pageable pageable) {
        Page<Aluno> alunos = alunoRepository.findAll(pageable);
        return alunos.map(aluno -> addLinks(new AlunoResponseDTO(aluno)));
    }

    @Transactional(readOnly = true)
    public AlunoResponseDTO findById(Long id) {
        Aluno aluno = getEntity(id);
        return addLinks(new AlunoResponseDTO(aluno));
    }

    @Transactional
    public AlunoResponseDTO insert(AlunoRequestDTO dto) {
        if (alunoRepository.existsByCpf(dto.getCpf())) {
            throw new CpfJaCadastrado("CPF ja cadastrado");
        }

        Aluno entity = new Aluno();
        copyDtoToEntity(dto, entity);
        Aluno novo = alunoRepository.save(entity);
        return addLinks(new AlunoResponseDTO(novo));
    }

    @Transactional
    public AlunoResponseDTO update(Long id, AlunoRequestDTO dto) {
        Aluno entity = getEntity(id);

        Optional<Aluno> cpfOwner = alunoRepository.findByCpf(dto.getCpf());
        if (cpfOwner.isPresent() && !cpfOwner.get().getId().equals(id)) {
            throw new CpfJaCadastrado("CPF ja cadastrado");
        }

        copyDtoToEntity(dto, entity);
        entity = alunoRepository.save(entity);
        return addLinks(new AlunoResponseDTO(entity));
    }

    @Transactional
    public void delete(Long id) {
        Aluno entity = getEntity(id);
        try {
            alunoRepository.delete(entity);
            alunoRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ErroNoBancoDeDados("Nao foi possivel excluir o aluno porque existem registros vinculados");
        }
    }

    @Transactional
    public AlunoResponseDTO ativar(Long id) {
        Aluno entity = getEntity(id);
        entity.setStatus(StatusAluno.ATIVO);
        return addLinks(new AlunoResponseDTO(alunoRepository.save(entity)));
    }

    @Transactional
    public AlunoResponseDTO inativar(Long id) {
        Aluno entity = getEntity(id);
        entity.setStatus(StatusAluno.INATIVO);
        return addLinks(new AlunoResponseDTO(alunoRepository.save(entity)));
    }

    private Aluno getEntity(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontrado("Aluno nao encontrado"));
    }

    private void copyDtoToEntity(AlunoRequestDTO dto, Aluno entity) {
        entity.setNome(dto.getNome());
        entity.setCpf(dto.getCpf());
        entity.setEmail(dto.getEmail());
        entity.setTelefone(dto.getTelefone());
        entity.setDataNascimento(dto.getDataNascimento());
        entity.setStatus(dto.getStatus() == null ? StatusAluno.ATIVO : dto.getStatus());
    }

    private AlunoResponseDTO addLinks(AlunoResponseDTO dto) {
        return dto
                .add(linkTo(methodOn(AlunoResource.class).aluno(dto.getId())).withSelfRel())
                .add(linkTo(methodOn(AlunoResource.class).alunos(Pageable.unpaged())).withRel("todos os alunos"))
                .add(linkTo(methodOn(AlunoResource.class).update(dto.getId(), null)).withRel("atualizar aluno"))
                .add(linkTo(methodOn(AlunoResource.class).delete(dto.getId())).withRel("excluir aluno"))
                .add(linkTo(methodOn(AlunoResource.class).ativar(dto.getId())).withRel("ativar aluno"))
                .add(linkTo(methodOn(AlunoResource.class).inativar(dto.getId())).withRel("inativar aluno"))
                .add(linkTo(methodOn(MatriculaResource.class).matriculaPorAluno(dto.getId())).withRel("matricula do aluno"))
                .add(linkTo(methodOn(TreinoResource.class).treinosPorAluno(dto.getId(), Pageable.unpaged())).withRel("treinos do aluno"));
    }
}
