package br.ifmg.academia_2026.resources;

import br.ifmg.academia_2026.dto.PlanoRequestDTO;
import br.ifmg.academia_2026.dto.PlanoResponseDTO;
import br.ifmg.academia_2026.service.PlanoService;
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
@RequestMapping("/planos")
@Tag(name = "Planos", description = "Planos da academia")
public class PlanoResource {

    @Autowired
    private PlanoService planoService;

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PostMapping
    @Operation(summary = "Cadastrar plano")
    public ResponseEntity<PlanoResponseDTO> insert(@RequestBody @Valid PlanoRequestDTO dto) {
        PlanoResponseDTO retorno = planoService.insert(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(retorno.getId()).toUri();
        return ResponseEntity.created(location).body(retorno);
    }

    @GetMapping
    @Operation(summary = "Listar planos")
    public ResponseEntity<Page<PlanoResponseDTO>> planos(Pageable pageable) {
        Page<PlanoResponseDTO> planos = planoService.findAll(pageable);
        return ResponseEntity.ok().body(planos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar plano por id")
    public ResponseEntity<PlanoResponseDTO> plano(@PathVariable Long id) {
        PlanoResponseDTO dto = planoService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar plano")
    public ResponseEntity<PlanoResponseDTO> update(@PathVariable Long id, @RequestBody @Valid PlanoRequestDTO dto) {
        PlanoResponseDTO retorno = planoService.update(id, dto);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @DeleteMapping("/{id}")
    @Operation(summary = "Inativar plano")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        planoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PatchMapping("/{id}/ativar")
    @Operation(summary = "Ativar plano")
    public ResponseEntity<PlanoResponseDTO> ativar(@PathVariable Long id) {
        PlanoResponseDTO retorno = planoService.ativar(id);
        return ResponseEntity.ok().body(retorno);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPCIONISTA')")
    @PatchMapping("/{id}/inativar")
    @Operation(summary = "Inativar plano")
    public ResponseEntity<PlanoResponseDTO> inativar(@PathVariable Long id) {
        PlanoResponseDTO retorno = planoService.inativar(id);
        return ResponseEntity.ok().body(retorno);
    }
}
