package br.ifmg.academia_2026.resources;

import br.ifmg.academia_2026.dto.MatriculaRequestDTO;
import br.ifmg.academia_2026.dto.MatriculaResponseDTO;
import br.ifmg.academia_2026.service.MatriculaService;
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
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/matriculas")
@Tag(name = "Matriculas", description = "Matriculas de alunos em planos")
public class MatriculaResource {

    @Autowired
    private MatriculaService matriculaService;

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PostMapping
    @Operation(summary = "Cadastrar matricula")
    public ResponseEntity<MatriculaResponseDTO> insert(@RequestBody @Valid MatriculaRequestDTO dto) {
        MatriculaResponseDTO retorno = matriculaService.insert(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(retorno.getId()).toUri();
        return ResponseEntity.created(location).body(retorno);
    }

    @GetMapping
    @Operation(summary = "Listar matriculas")
    public ResponseEntity<Page<MatriculaResponseDTO>> matriculas(Pageable pageable) {
        Page<MatriculaResponseDTO> matriculas = matriculaService.findAll(pageable);
        return ResponseEntity.ok().body(matriculas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar matricula por id")
    public ResponseEntity<MatriculaResponseDTO> matricula(@PathVariable Long id) {
        MatriculaResponseDTO dto = matriculaService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping("/aluno/{alunoId}")
    @Operation(summary = "Buscar matricula por aluno")
    public ResponseEntity<MatriculaResponseDTO> matriculaPorAluno(@PathVariable Long alunoId) {
        MatriculaResponseDTO dto = matriculaService.findByAlunoId(alunoId);
        return ResponseEntity.ok().body(dto);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar matricula")
    public ResponseEntity<MatriculaResponseDTO> update(@PathVariable Long id, @RequestBody @Valid MatriculaRequestDTO dto) {
        MatriculaResponseDTO retorno = matriculaService.update(id, dto);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Cancelar matricula")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        matriculaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar matricula")
    public ResponseEntity<MatriculaResponseDTO> cancelar(@PathVariable Long id) {
        MatriculaResponseDTO retorno = matriculaService.cancelar(id);
        return ResponseEntity.ok().body(retorno);
    }
}
