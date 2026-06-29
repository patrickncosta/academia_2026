package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.entities.Usuario;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.hateoas.RepresentationModel;

public class UsuarioResponseDTO extends RepresentationModel<UsuarioResponseDTO> {

    @Schema(example = "1")
    private Long id;

    @Schema(example = "Administrador")
    private String nome;

    @Schema(example = "admin@academia.com")
    private String email;

    @Schema(example = "ADMIN")
    private String role;

    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
        this.role = usuario.getPerfis().stream()
                .findFirst()
                .map(role -> role.getNome().replace("ROLE_", ""))
                .orElse(null);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
