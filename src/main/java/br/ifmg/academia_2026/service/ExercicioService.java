package br.ifmg.academia_2026.service;

import br.ifmg.academia_2026.dto.ExercicioRequestDTO;
import br.ifmg.academia_2026.dto.ExercicioResponseDTO;
import br.ifmg.academia_2026.entities.Exercicio;
import br.ifmg.academia_2026.entities.Treino;
import br.ifmg.academia_2026.repositories.ExercicioRepository;
import br.ifmg.academia_2026.repositories.TreinoRepository;
import br.ifmg.academia_2026.resources.ExercicioResource;
import br.ifmg.academia_2026.resources.TreinoResource;
import br.ifmg.academia_2026.service.exception.ErroNoBancoDeDados;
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
public class ExercicioService {

    @Autowired
    private ExercicioRepository exercicioRepository;

    @Autowired
    private TreinoRepository treinoRepository;

    @Transactional(readOnly = true)
    public Page<ExercicioResponseDTO> findAll(Pageable pageable) {
        Page<Exercicio> exercicios = exercicioRepository.findAll(pageable);
        return exercicios.map(exercicio -> addLinks(new ExercicioResponseDTO(exercicio)));
    }

    @Transactional(readOnly = true)
    public Page<ExercicioResponseDTO> findByTreinoId(Long treinoId, Pageable pageable) {
        if (!treinoRepository.existsById(treinoId)) {
            throw new RegistroNaoEncontrado("Treino nao encontrado para consulta de exercicios");
        }
        Page<Exercicio> exercicios = exercicioRepository.findByTreinoId(treinoId, pageable);
        return exercicios.map(exercicio -> addLinks(new ExercicioResponseDTO(exercicio)));
    }

    @Transactional(readOnly = true)
    public ExercicioResponseDTO findById(Long id) {
        Exercicio exercicio = getEntity(id);
        return addLinks(new ExercicioResponseDTO(exercicio));
    }

    @Transactional
    public ExercicioResponseDTO insert(ExercicioRequestDTO dto) {
        Exercicio entity = new Exercicio();
        copyDtoToEntity(dto, entity);
        Exercicio novo = exercicioRepository.save(entity);
        return addLinks(new ExercicioResponseDTO(novo));
    }

    @Transactional
    public ExercicioResponseDTO update(Long id, ExercicioRequestDTO dto) {
        Exercicio entity = getEntity(id);
        copyDtoToEntity(dto, entity);
        entity = exercicioRepository.save(entity);
        return addLinks(new ExercicioResponseDTO(entity));
    }

    @Transactional
    public void delete(Long id) {
        if (!exercicioRepository.existsById(id)) {
            throw new RegistroNaoEncontrado("Exercicio nao encontrado ao tentar ser excluido");
        }

        try {
            exercicioRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new ErroNoBancoDeDados(e.getMessage());
        }
    }

    private Exercicio getEntity(Long id) {
        return exercicioRepository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontrado("Exercicio nao encontrado"));
    }

    private void copyDtoToEntity(ExercicioRequestDTO dto, Exercicio entity) {
        Treino treino = treinoRepository.findById(dto.getTreinoId())
                .orElseThrow(() -> new RegistroNaoEncontrado("Treino nao encontrado para exercicio"));

        entity.setTreino(treino);
        entity.setNome(dto.getNome());
        entity.setGrupoMuscular(dto.getGrupoMuscular());
        entity.setSeries(dto.getSeries());
        entity.setRepeticoes(dto.getRepeticoes());
        entity.setCarga(dto.getCarga());
        entity.setObservacoes(dto.getObservacoes());
    }

    private ExercicioResponseDTO addLinks(ExercicioResponseDTO dto) {
        return dto
                .add(linkTo(methodOn(ExercicioResource.class).exercicio(dto.getId())).withSelfRel())
                .add(linkTo(methodOn(ExercicioResource.class).exercicios(Pageable.unpaged())).withRel("todos os exercicios"))
                .add(linkTo(methodOn(ExercicioResource.class).update(dto.getId(), null)).withRel("atualizar exercicio"))
                .add(linkTo(methodOn(ExercicioResource.class).delete(dto.getId())).withRel("apagar exercicio"))
                .add(linkTo(methodOn(TreinoResource.class).treino(dto.getTreinoId())).withRel("treino"));
    }
}
