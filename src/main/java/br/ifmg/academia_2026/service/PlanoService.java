package br.ifmg.academia_2026.service;

import br.ifmg.academia_2026.constants.StatusPlano;
import br.ifmg.academia_2026.dto.PlanoRequestDTO;
import br.ifmg.academia_2026.dto.PlanoResponseDTO;
import br.ifmg.academia_2026.entities.Plano;
import br.ifmg.academia_2026.repositories.PlanoRepository;
import br.ifmg.academia_2026.resources.PlanoResource;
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
public class PlanoService {

    @Autowired
    private PlanoRepository planoRepository;

    @Transactional(readOnly = true)
    public Page<PlanoResponseDTO> findAll(Pageable pageable) {
        Page<Plano> planos = planoRepository.findAll(pageable);
        return planos.map(plano -> addLinks(new PlanoResponseDTO(plano)));
    }

    @Transactional(readOnly = true)
    public PlanoResponseDTO findById(Long id) {
        Plano plano = getEntity(id);
        return addLinks(new PlanoResponseDTO(plano));
    }

    @Transactional
    public PlanoResponseDTO insert(PlanoRequestDTO dto) {
        Plano entity = new Plano();
        copyDtoToEntity(dto, entity);
        Plano novo = planoRepository.save(entity);
        return addLinks(new PlanoResponseDTO(novo));
    }

    @Transactional
    public PlanoResponseDTO update(Long id, PlanoRequestDTO dto) {
        Plano entity = getEntity(id);
        copyDtoToEntity(dto, entity);
        entity = planoRepository.save(entity);
        return addLinks(new PlanoResponseDTO(entity));
    }

    @Transactional
    public void delete(Long id) {
        Plano entity = getEntity(id);
        try {
            planoRepository.delete(entity);
            planoRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ErroNoBancoDeDados("Nao foi possivel excluir o plano porque existem matriculas vinculadas");
        }
    }

    @Transactional
    public PlanoResponseDTO ativar(Long id) {
        Plano entity = getEntity(id);
        entity.setStatus(StatusPlano.ATIVO);
        return addLinks(new PlanoResponseDTO(planoRepository.save(entity)));
    }

    @Transactional
    public PlanoResponseDTO inativar(Long id) {
        Plano entity = getEntity(id);
        entity.setStatus(StatusPlano.INATIVO);
        return addLinks(new PlanoResponseDTO(planoRepository.save(entity)));
    }

    private Plano getEntity(Long id) {
        return planoRepository.findById(id)
                .orElseThrow(() -> new RegistroNaoEncontrado("Plano nao encontrado"));
    }

    private void copyDtoToEntity(PlanoRequestDTO dto, Plano entity) {
        entity.setNome(dto.getNome());
        entity.setDescricao(dto.getDescricao());
        entity.setValorMensal(dto.getValorMensal());
        entity.setDuracaoMeses(dto.getDuracaoMeses());
        entity.setStatus(dto.getStatus() == null ? StatusPlano.ATIVO : dto.getStatus());
    }

    private PlanoResponseDTO addLinks(PlanoResponseDTO dto) {
        return dto
                .add(linkTo(methodOn(PlanoResource.class).plano(dto.getId())).withSelfRel())
                .add(linkTo(methodOn(PlanoResource.class).planos(Pageable.unpaged())).withRel("todos os planos"))
                .add(linkTo(methodOn(PlanoResource.class).update(dto.getId(), null)).withRel("atualizar plano"))
                .add(linkTo(methodOn(PlanoResource.class).delete(dto.getId())).withRel("excluir plano"))
                .add(linkTo(methodOn(PlanoResource.class).ativar(dto.getId())).withRel("ativar plano"))
                .add(linkTo(methodOn(PlanoResource.class).inativar(dto.getId())).withRel("inativar plano"));
    }
}
