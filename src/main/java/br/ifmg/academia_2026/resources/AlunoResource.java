package br.ifmg.academia_2026.resources;

import br.ifmg.academia_2026.dto.AlunoRequestDTO;
import br.ifmg.academia_2026.dto.AlunoResponseDTO;
import br.ifmg.academia_2026.service.AlunoService;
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
@RequestMapping("/alunos")
@Tag(name = "Alunos", description = "Cadastro e controle de status dos alunos")
public class AlunoResource {

    @Autowired
    private AlunoService alunoService;

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PostMapping
    @Operation(summary = "Cadastrar aluno")
    public ResponseEntity<AlunoResponseDTO> insert(@RequestBody @Valid AlunoRequestDTO dto) {
        AlunoResponseDTO retorno = alunoService.insert(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(retorno.getId()).toUri();
        return ResponseEntity.created(location).body(retorno);
    }

    @GetMapping
    @Operation(summary = "Listar alunos")
    public ResponseEntity<Page<AlunoResponseDTO>> alunos(Pageable pageable) {
        Page<AlunoResponseDTO> alunos = alunoService.findAll(pageable);
        return ResponseEntity.ok().body(alunos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar aluno por id")
    public ResponseEntity<AlunoResponseDTO> aluno(@PathVariable Long id) {
        AlunoResponseDTO dto = alunoService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar aluno")
    public ResponseEntity<AlunoResponseDTO> update(@PathVariable Long id, @RequestBody @Valid AlunoRequestDTO dto) {
        AlunoResponseDTO retorno = alunoService.update(id, dto);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Inativar aluno")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        alunoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PatchMapping("/{id}/ativar")
    @Operation(summary = "Ativar aluno")
    public ResponseEntity<AlunoResponseDTO> ativar(@PathVariable Long id) {
        AlunoResponseDTO retorno = alunoService.ativar(id);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PatchMapping("/{id}/inativar")
    @Operation(summary = "Inativar aluno")
    public ResponseEntity<AlunoResponseDTO> inativar(@PathVariable Long id) {
        AlunoResponseDTO retorno = alunoService.inativar(id);
        return ResponseEntity.ok().body(retorno);
    }
}
