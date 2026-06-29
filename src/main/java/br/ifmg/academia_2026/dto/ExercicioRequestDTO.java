package br.ifmg.academia_2026.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ExercicioRequestDTO {

    @Schema(example = "1")
    @NotNull(message = "treinoId e obrigatorio")
    private Long treinoId;

    @Schema(example = "Supino reto")
    @NotBlank(message = "nome e obrigatorio")
    @Size(min = 2, max = 100, message = "nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @Schema(example = "Peitoral")
    @NotBlank(message = "grupo muscular e obrigatorio")
    private String grupoMuscular;

    @Schema(example = "4")
    @NotNull(message = "series e obrigatorio")
    @Positive(message = "series deve ser positivo")
    private Integer series;

    @Schema(example = "12")
    @NotNull(message = "repeticoes e obrigatorio")
    @Positive(message = "repeticoes deve ser positivo")
    private Integer repeticoes;

    @Schema(example = "30")
    @Positive(message = "carga deve ser positiva")
    private Double carga;

    @Schema(example = "Manter controle na descida")
    private String observacoes;

    public Long getTreinoId() {
        return treinoId;
    }

    public void setTreinoId(Long treinoId) {
        this.treinoId = treinoId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    public void setGrupoMuscular(String grupoMuscular) {
        this.grupoMuscular = grupoMuscular;
    }

    public Integer getSeries() {
        return series;
    }

    public void setSeries(Integer series) {
        this.series = series;
    }

    public Integer getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(Integer repeticoes) {
        this.repeticoes = repeticoes;
    }

    public Double getCarga() {
        return carga;
    }

    public void setCarga(Double carga) {
        this.carga = carga;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
