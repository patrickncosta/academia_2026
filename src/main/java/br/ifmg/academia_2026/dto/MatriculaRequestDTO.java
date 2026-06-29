package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.constants.StatusMatricula;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class MatriculaRequestDTO {

    @Schema(example = "1")
    @NotNull(message = "alunoId e obrigatorio")
    private Long alunoId;

    @Schema(example = "1")
    @NotNull(message = "planoId e obrigatorio")
    private Long planoId;

    @Schema(example = "2026-06-22")
    @NotNull(message = "data de inicio e obrigatoria")
    @FutureOrPresent(message = "data de inicio nao pode estar no passado")
    private LocalDate dataInicio;

    @Schema(example = "2026-07-22")
    private LocalDate dataFim;

    @Schema(example = "ATIVA", allowableValues = {"ATIVA", "CANCELADA", "EXPIRADA"})
    private StatusMatricula status;

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public Long getPlanoId() {
        return planoId;
    }

    public void setPlanoId(Long planoId) {
        this.planoId = planoId;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public StatusMatricula getStatus() {
        return status;
    }

    public void setStatus(StatusMatricula status) {
        this.status = status;
    }
}
