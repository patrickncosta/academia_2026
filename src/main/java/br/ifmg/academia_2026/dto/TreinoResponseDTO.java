package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.constants.StatusTreino;
import br.ifmg.academia_2026.entities.Treino;
import org.springframework.hateoas.RepresentationModel;

import java.time.Instant;

public class TreinoResponseDTO extends RepresentationModel<TreinoResponseDTO> {

    private Long id;
    private Long alunoId;
    private String alunoNome;
    private Long professorId;
    private String professorNome;
    private String nome;
    private String objetivo;
    private Instant dataCriacao;
    private StatusTreino status;

    public TreinoResponseDTO() {
    }

    public TreinoResponseDTO(Treino treino) {
        this.id = treino.getId();
        this.alunoId = treino.getAluno().getId();
        this.alunoNome = treino.getAluno().getNome();
        this.professorId = treino.getProfessor().getId();
        this.professorNome = treino.getProfessor().getNome();
        this.nome = treino.getNome();
        this.objetivo = treino.getObjetivo();
        this.dataCriacao = treino.getDataCriacao();
        this.status = treino.getStatus();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public String getAlunoNome() {
        return alunoNome;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public void setProfessorId(Long professorId) {
        this.professorId = professorId;
    }

    public String getProfessorNome() {
        return professorNome;
    }

    public void setProfessorNome(String professorNome) {
        this.professorNome = professorNome;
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

    public Instant getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Instant dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public StatusTreino getStatus() {
        return status;
    }

    public void setStatus(StatusTreino status) {
        this.status = status;
    }
}
