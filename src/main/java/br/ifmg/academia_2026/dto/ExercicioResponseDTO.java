package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.entities.Exercicio;
import org.springframework.hateoas.RepresentationModel;

public class ExercicioResponseDTO extends RepresentationModel<ExercicioResponseDTO> {

    private Long id;
    private Long treinoId;
    private String treinoNome;
    private String nome;
    private String grupoMuscular;
    private Integer series;
    private Integer repeticoes;
    private Double carga;
    private String observacoes;

    public ExercicioResponseDTO() {
    }

    public ExercicioResponseDTO(Exercicio exercicio) {
        this.id = exercicio.getId();
        this.treinoId = exercicio.getTreino().getId();
        this.treinoNome = exercicio.getTreino().getNome();
        this.nome = exercicio.getNome();
        this.grupoMuscular = exercicio.getGrupoMuscular();
        this.series = exercicio.getSeries();
        this.repeticoes = exercicio.getRepeticoes();
        this.carga = exercicio.getCarga();
        this.observacoes = exercicio.getObservacoes();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTreinoId() {
        return treinoId;
    }

    public void setTreinoId(Long treinoId) {
        this.treinoId = treinoId;
    }

    public String getTreinoNome() {
        return treinoNome;
    }

    public void setTreinoNome(String treinoNome) {
        this.treinoNome = treinoNome;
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
