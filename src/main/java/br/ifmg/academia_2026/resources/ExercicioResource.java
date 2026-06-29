package br.ifmg.academia_2026.resources;

import br.ifmg.academia_2026.dto.ExercicioRequestDTO;
import br.ifmg.academia_2026.dto.ExercicioResponseDTO;
import br.ifmg.academia_2026.service.ExercicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/exercicios")
@Tag(name = "Exercicios", description = "Exercicios vinculados aos treinos")
public class ExercicioResource {

    @Autowired
    private ExercicioService exercicioService;

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @PostMapping
    @Operation(summary = "Cadastrar exercicio")
    public ResponseEntity<ExercicioResponseDTO> insert(@RequestBody @Valid ExercicioRequestDTO dto) {
        ExercicioResponseDTO retorno = exercicioService.insert(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(retorno.getId()).toUri();
        return ResponseEntity.created(location).body(retorno);
    }

    @GetMapping
    @Operation(summary = "Listar exercicios")
    public ResponseEntity<Page<ExercicioResponseDTO>> exercicios(Pageable pageable) {
        Page<ExercicioResponseDTO> exercicios = exercicioService.findAll(pageable);
        return ResponseEntity.ok().body(exercicios);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar exercicio por id")
    public ResponseEntity<ExercicioResponseDTO> exercicio(@PathVariable Long id) {
        ExercicioResponseDTO dto = exercicioService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping("/treino/{treinoId}")
    @Operation(summary = "Listar exercicios por treino")
    public ResponseEntity<Page<ExercicioResponseDTO>> exerciciosPorTreino(@PathVariable Long treinoId, Pageable pageable) {
        Page<ExercicioResponseDTO> exercicios = exercicioService.findByTreinoId(treinoId, pageable);
        return ResponseEntity.ok().body(exercicios);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar exercicio")
    public ResponseEntity<ExercicioResponseDTO> update(@PathVariable Long id, @RequestBody @Valid ExercicioRequestDTO dto) {
        ExercicioResponseDTO retorno = exercicioService.update(id, dto);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Apagar exercicio")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        exercicioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
