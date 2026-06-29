package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.constants.StatusTreino;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TreinoRequestDTO {

    @Schema(example = "1")
    @NotNull(message = "alunoId e obrigatorio")
    private Long alunoId;

    @Schema(example = "2")
    @NotNull(message = "professorId e obrigatorio")
    private Long professorId;

    @Schema(example = "Hipertrofia iniciante")
    @NotBlank(message = "nome e obrigatorio")
    @Size(min = 2, max = 100, message = "nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @Schema(example = "Ganho de massa muscular com seguranca")
    private String objetivo;

    @Schema(example = "ATIVO", allowableValues = {"ATIVO", "INATIVO"})
    private StatusTreino status;

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public void setProfessorId(Long professorId) {
        this.professorId = professorId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public StatusTreino getStatus() {
        return status;
    }

    public void setStatus(StatusTreino status) {
        this.status = status;
    }
}
