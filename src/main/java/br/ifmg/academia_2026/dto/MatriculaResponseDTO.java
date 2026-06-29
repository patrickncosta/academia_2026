package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.constants.StatusMatricula;
import br.ifmg.academia_2026.entities.Matricula;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

public class MatriculaResponseDTO extends RepresentationModel<MatriculaResponseDTO> {

    private Long id;
    private Long alunoId;
    private String alunoNome;
    private Long planoId;
    private String planoNome;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusMatricula status;

    public MatriculaResponseDTO() {
    }

    public MatriculaResponseDTO(Matricula matricula) {
        this.id = matricula.getId();
        this.alunoId = matricula.getAluno().getId();
        this.alunoNome = matricula.getAluno().getNome();
        this.planoId = matricula.getPlano().getId();
        this.planoNome = matricula.getPlano().getNome();
        this.dataInicio = matricula.getDataInicio();
        this.dataFim = matricula.getDataFim();
        this.status = matricula.getStatus();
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

    public Long getPlanoId() {
        return planoId;
    }

    public void setPlanoId(Long planoId) {
        this.planoId = planoId;
    }

    public String getPlanoNome() {
        return planoNome;
    }

    public void setPlanoNome(String planoNome) {
        this.planoNome = planoNome;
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
