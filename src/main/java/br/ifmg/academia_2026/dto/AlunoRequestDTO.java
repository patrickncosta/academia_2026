package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.constants.StatusAluno;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public class AlunoRequestDTO {

    @Schema(example = "Joao Silva")
    @NotBlank(message = "nome e obrigatorio")
    @Size(min = 2, max = 100, message = "nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @Schema(example = "12345678909")
    @NotBlank(message = "cpf e obrigatorio")
    @CPF(message = "cpf invalido")
    private String cpf;

    @Schema(example = "joao@email.com")
    @Email(message = "email invalido")
    private String email;

    @Schema(example = "(37) 99999-0000")
    private String telefone;

    @Schema(example = "2000-05-20")
    @Past(message = "data de nascimento deve estar no passado")
    private LocalDate dataNascimento;

    @Schema(example = "ATIVO", allowableValues = {"ATIVO", "INATIVO"})
    private StatusAluno status;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public StatusAluno getStatus() {
        return status;
    }

    public void setStatus(StatusAluno status) {
        this.status = status;
    }
}
