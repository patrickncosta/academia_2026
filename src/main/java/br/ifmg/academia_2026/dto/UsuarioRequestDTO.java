package br.ifmg.academia_2026.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioRequestDTO {

    @Schema(example = "Maria Professora")
    @NotBlank(message = "nome e obrigatorio")
    @Size(min = 2, max = 100, message = "nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @Schema(example = "professor@academia.com")
    @NotBlank(message = "email e obrigatorio")
    @Email(message = "email invalido")
    private String email;

    @Schema(example = "123456")
    @NotBlank(message = "senha e obrigatoria")
    @Size(min = 6, max = 60, message = "senha deve ter entre 6 e 60 caracteres")
    private String senha;

    @Schema(example = "PROFESSOR", allowableValues = {"ADMIN", "PROFESSOR", "RECEPCIONISTA"})
    @NotBlank(message = "role e obrigatoria")
    private String role;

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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
