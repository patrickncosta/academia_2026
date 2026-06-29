package br.ifmg.academia_2026.resources;

import br.ifmg.academia_2026.dto.TreinoRequestDTO;
import br.ifmg.academia_2026.dto.TreinoResponseDTO;
import br.ifmg.academia_2026.service.TreinoService;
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
@RequestMapping("/treinos")
@Tag(name = "Treinos", description = "Treinos dos alunos")
public class TreinoResource {

    @Autowired
    private TreinoService treinoService;

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @PostMapping
    @Operation(summary = "Cadastrar treino")
    public ResponseEntity<TreinoResponseDTO> insert(@RequestBody @Valid TreinoRequestDTO dto) {
        TreinoResponseDTO retorno = treinoService.insert(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(retorno.getId()).toUri();
        return ResponseEntity.created(location).body(retorno);
    }

    @GetMapping
    @Operation(summary = "Listar treinos")
    public ResponseEntity<Page<TreinoResponseDTO>> treinos(Pageable pageable) {
        Page<TreinoResponseDTO> treinos = treinoService.findAll(pageable);
        return ResponseEntity.ok().body(treinos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar treino por id")
    public ResponseEntity<TreinoResponseDTO> treino(@PathVariable Long id) {
        TreinoResponseDTO dto = treinoService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping("/aluno/{alunoId}")
    @Operation(summary = "Listar treinos por aluno")
    public ResponseEntity<Page<TreinoResponseDTO>> treinosPorAluno(@PathVariable Long alunoId, Pageable pageable) {
        Page<TreinoResponseDTO> treinos = treinoService.findByAlunoId(alunoId, pageable);
        return ResponseEntity.ok().body(treinos);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar treino")
    public ResponseEntity<TreinoResponseDTO> update(@PathVariable Long id, @RequestBody @Valid TreinoRequestDTO dto) {
        TreinoResponseDTO retorno = treinoService.update(id, dto);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Inativar treino")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        treinoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @PatchMapping("/{id}/ativar")
    @Operation(summary = "Ativar treino")
    public ResponseEntity<TreinoResponseDTO> ativar(@PathVariable Long id) {
        TreinoResponseDTO retorno = treinoService.ativar(id);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'PROFESSOR')")
    @PatchMapping("/{id}/inativar")
    @Operation(summary = "Inativar treino")
    public ResponseEntity<TreinoResponseDTO> inativar(@PathVariable Long id) {
        TreinoResponseDTO retorno = treinoService.inativar(id);
        return ResponseEntity.ok().body(retorno);
    }
}
