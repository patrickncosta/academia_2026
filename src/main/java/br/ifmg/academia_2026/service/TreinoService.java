package br.ifmg.academia_2026.service;

import br.ifmg.academia_2026.constants.StatusAluno;
import br.ifmg.academia_2026.constants.StatusTreino;
import br.ifmg.academia_2026.dto.TreinoRequestDTO;
import br.ifmg.academia_2026.dto.TreinoResponseDTO;
import br.ifmg.academia_2026.entities.Aluno;
import br.ifmg.academia_2026.entities.Treino;
import br.ifmg.academia_2026.entities.Usuario;
import br.ifmg.academia_2026.repositories.AlunoRepository;
import br.ifmg.academia_2026.repositories.TreinoRepository;
import br.ifmg.academia_2026.repositories.UsuarioRepository;
import br.ifmg.academia_2026.resources.AlunoResource;
import br.ifmg.academia_2026.resources.ExercicioResource;
import br.ifmg.academia_2026.resources.TreinoResource;
import br.ifmg.academia_2026.service.exception.ErroNoBancoDeDados;
import br.ifmg.academia_2026.service.exception.NegocioException;
import br.ifmg.academia_2026.service.exception.RegistroNaoEncontrado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class TreinoService {

    @Autowired
    private TreinoRepository treinoRepository;

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)
    public Page<TreinoResponseDTO> findAll(Pageable pageable) {
        Page<Treino> treinos = treinoRepository.findAll(pageable);
        return treinos.map(treino -> addLinks(new TreinoResponseDTO(treino)));
    }

    @Transactional(readOnly = true)
    public Page<TreinoResponseDTO> findByAlunoId(Long alunoId, Pageable pageable) {
        if (!alunoRepository.existsById(alunoId)) {
            throw new RegistroNaoEncontrado("Aluno nao encontrado para consulta de treinos");
        }
        Page<Treino> treinos = treinoRepository.findByAlunoId(alunoId, pageable);
        return treinos.map(treino -> addLinks(new TreinoResponseDTO(treino)));
    }

    @Transactional(readOnly = true)
    public TreinoResponseDTO findById(Long id) {
        Treino treino = getEntity(id);
        return addLinks(new TreinoResponseDTO(treino));
    }

    @Transactional
    public TreinoResponseDTO insert(TreinoRequestDTO dto) {
        Treino entity = new Treino();
        copyDtoToEntity(dto, entity);
        Treino novo = treinoRepository.save(entity);
        return addLinks(new TreinoResponseDTO(novo));
    }

    @Transactional
    public TreinoResponseDTO update(Long id, TreinoRequestDTO dto) {
        Treino entity = getEntity(id);
        copyDtoToEntity(dto, entity);
        entity = treinoRepository.save(entity);
        return addLinks(new TreinoResponseDTO(entity));
    }

    @Transactional
    public void delete(Long id) {
        Treino entity = getEntity(id);
        try {
            treinoRepository.delete(entity);
            treinoRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ErroNoBancoDeDados("Nao foi possivel excluir o treino porque existem exercicios vinculados");
        }
    }

    @Transactional
    public TreinoResponseDTO ativar(Long id) {
        Treino entity = getEntity(id);
        entity.setStatus(StatusTreino.ATIVO);
        return addLinks(new TreinoResponseDTO(treinoRepository.save(entity)));
    }

    @Transactional
    public TreinoResponseDTO inativar(Long id) {
        Treino entity = getEntity(id);
        entity.setStatus(StatusTreino.INATIVO);
        return addLinks(new TreinoResponseDTO(treinoRepository.save(entity)));
    }

    private Treino getEntity(Long id) {
        return treinoRepository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontrado("Treino nao encontrado"));
    }

    private void copyDtoToEntity(TreinoRequestDTO dto, Treino entity) {
        Aluno aluno = alunoRepository.findById(dto.getAlunoId())
                .orElseThrow(() -> new RegistroNaoEncontrado("Aluno nao encontrado para treino"));
        Usuario professor = usuarioRepository.findById(dto.getProfessorId())
                .orElseThrow(() -> new RegistroNaoEncontrado("Professor nao encontrado para treino"));

        if (aluno.getStatus() == StatusAluno.INATIVO) {
            throw new NegocioException("Nao e permitido criar treino para aluno inativo");
        }
        if (!professor.hasRole("ROLE_PROFESSOR") && !professor.hasRole("ROLE_ADMIN")) {
            throw new NegocioException("Usuario informado nao possui perfil de professor");
        }

        entity.setAluno(aluno);
        entity.setProfessor(professor);
        entity.setNome(dto.getNome());
        entity.setObjetivo(dto.getObjetivo());
        entity.setStatus(dto.getStatus() == null ? StatusTreino.ATIVO : dto.getStatus());
    }

    private TreinoResponseDTO addLinks(TreinoResponseDTO dto) {
        return dto
                .add(linkTo(methodOn(TreinoResource.class).treino(dto.getId())).withSelfRel())
                .add(linkTo(methodOn(TreinoResource.class).treinos(Pageable.unpaged())).withRel("todos os treinos"))
                .add(linkTo(methodOn(TreinoResource.class).update(dto.getId(), null)).withRel("atualizar treino"))
                .add(linkTo(methodOn(TreinoResource.class).delete(dto.getId())).withRel("excluir treino"))
                .add(linkTo(methodOn(TreinoResource.class).ativar(dto.getId())).withRel("ativar treino"))
                .add(linkTo(methodOn(TreinoResource.class).inativar(dto.getId())).withRel("inativar treino"))
                .add(linkTo(methodOn(AlunoResource.class).aluno(dto.getAlunoId())).withRel("aluno"))
                .add(linkTo(methodOn(ExercicioResource.class).exerciciosPorTreino(dto.getId(), Pageable.unpaged())).withRel("exercicios do treino"));
    }
}
