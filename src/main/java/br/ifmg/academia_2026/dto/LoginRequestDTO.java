package br.ifmg.academia_2026.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequestDTO {

    @Schema(example = "admin@academia.com")
    @NotBlank(message = "email e obrigatorio")
    @Email(message = "email invalido")
    private String email;

    @Schema(example = "admin123")
    @NotBlank(message = "senha e obrigatoria")
    private String senha;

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
}
