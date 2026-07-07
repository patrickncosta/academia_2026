package br.ifmg.academia_2026.service;

import br.ifmg.academia_2026.constants.StatusAluno;
import br.ifmg.academia_2026.constants.StatusMatricula;
import br.ifmg.academia_2026.constants.StatusPlano;
import br.ifmg.academia_2026.dto.MatriculaRequestDTO;
import br.ifmg.academia_2026.dto.MatriculaResponseDTO;
import br.ifmg.academia_2026.entities.Aluno;
import br.ifmg.academia_2026.entities.Matricula;
import br.ifmg.academia_2026.entities.Plano;
import br.ifmg.academia_2026.repositories.AlunoRepository;
import br.ifmg.academia_2026.repositories.MatriculaRepository;
import br.ifmg.academia_2026.repositories.PlanoRepository;
import br.ifmg.academia_2026.resources.AlunoResource;
import br.ifmg.academia_2026.resources.MatriculaResource;
import br.ifmg.academia_2026.resources.PlanoResource;
import br.ifmg.academia_2026.service.exception.ErroNoBancoDeDados;
import br.ifmg.academia_2026.service.exception.NegocioException;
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
public class MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private PlanoRepository planoRepository;

    @Transactional(readOnly = true)
    public Page<MatriculaResponseDTO> findAll(Pageable pageable) {
        Page<Matricula> matriculas = matriculaRepository.findAll(pageable);
        return matriculas.map(matricula -> addLinks(new MatriculaResponseDTO(matricula)));
    }

    @Transactional(readOnly = true)
    public MatriculaResponseDTO findById(Long id) {
        Matricula matricula = getEntity(id);
        return addLinks(new MatriculaResponseDTO(matricula));
    }

    @Transactional(readOnly = true)
    public MatriculaResponseDTO findByAlunoId(Long alunoId) {
        Matricula matricula = matriculaRepository.findByAlunoId(alunoId)
                .orElseThrow(() -> new RegistroNaoEncontrado("Matricula do aluno nao encontrada"));
        return addLinks(new MatriculaResponseDTO(matricula));
    }

    @Transactional
    public MatriculaResponseDTO insert(MatriculaRequestDTO dto) {
        Matricula entity = new Matricula();
        copyDtoToEntity(dto, entity);
        Matricula novo = matriculaRepository.save(entity);
        return addLinks(new MatriculaResponseDTO(novo));
    }

    @Transactional
    public MatriculaResponseDTO update(Long id, MatriculaRequestDTO dto) {
        Matricula entity = getEntity(id);
        copyDtoToEntity(dto, entity);
        entity = matriculaRepository.save(entity);
        return addLinks(new MatriculaResponseDTO(entity));
    }

    @Transactional
    public void delete(Long id) {
        Matricula entity = getEntity(id);
        try {
            matriculaRepository.delete(entity);
            matriculaRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ErroNoBancoDeDados("Nao foi possivel excluir a matricula porque existem registros vinculados");
        }
    }

    @Transactional
    public MatriculaResponseDTO cancelar(Long id) {
        Matricula entity = getEntity(id);
        entity.setStatus(StatusMatricula.CANCELADA);
        return addLinks(new MatriculaResponseDTO(matriculaRepository.save(entity)));
    }

    private Matricula getEntity(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontrado("Matricula nao encontrada"));
    }

    private void copyDtoToEntity(MatriculaRequestDTO dto, Matricula entity) {
        Aluno aluno = alunoRepository.findById(dto.getAlunoId())
                .orElseThrow(() -> new RegistroNaoEncontrado("Aluno nao encontrado para matricula"));
        Plano plano = planoRepository.findById(dto.getPlanoId())
                .orElseThrow(() -> new RegistroNaoEncontrado("Plano nao encontrado para matricula"));

        if (aluno.getStatus() == StatusAluno.INATIVO) {
            throw new NegocioException("Nao e permitido matricular aluno inativo");
        }
        if (plano.getStatus() == StatusPlano.INATIVO) {
            throw new NegocioException("Nao e permitido usar plano inativo");
        }

        Optional<Matricula> matriculaDoAluno = matriculaRepository.findByAlunoId(aluno.getId());
        if (matriculaDoAluno.isPresent()
                && (entity.getId() == null || !matriculaDoAluno.get().getId().equals(entity.getId()))) {
            throw new NegocioException("Aluno ja possui matricula");
        }

        entity.setAluno(aluno);
        entity.setPlano(plano);
        entity.setDataInicio(dto.getDataInicio());
        entity.setDataFim(dto.getDataFim() == null
                ? dto.getDataInicio().plusMonths(plano.getDuracaoMeses())
                : dto.getDataFim());
        entity.setStatus(dto.getStatus() == null ? StatusMatricula.ATIVA : dto.getStatus());
    }

    private MatriculaResponseDTO addLinks(MatriculaResponseDTO dto) {
        return dto
                .add(linkTo(methodOn(MatriculaResource.class).matricula(dto.getId())).withSelfRel())
                .add(linkTo(methodOn(MatriculaResource.class).matriculas(Pageable.unpaged())).withRel("todas as matriculas"))
                .add(linkTo(methodOn(MatriculaResource.class).update(dto.getId(), null)).withRel("atualizar matricula"))
                .add(linkTo(methodOn(MatriculaResource.class).delete(dto.getId())).withRel("excluir matricula"))
                .add(linkTo(methodOn(MatriculaResource.class).cancelar(dto.getId())).withRel("cancelar matricula"))
                .add(linkTo(methodOn(AlunoResource.class).aluno(dto.getAlunoId())).withRel("aluno"))
                .add(linkTo(methodOn(PlanoResource.class).plano(dto.getPlanoId())).withRel("plano"));
    }
}
