package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.constants.StatusPlano;
import br.ifmg.academia_2026.entities.Plano;
import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;

public class PlanoResponseDTO extends RepresentationModel<PlanoResponseDTO> {

    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal valorMensal;
    private Integer duracaoMeses;
    private StatusPlano status;

    public PlanoResponseDTO() {
    }

    public PlanoResponseDTO(Plano plano) {
        this.id = plano.getId();
        this.nome = plano.getNome();
        this.descricao = plano.getDescricao();
        this.valorMensal = plano.getValorMensal();
        this.duracaoMeses = plano.getDuracaoMeses();
        this.status = plano.getStatus();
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValorMensal() {
        return valorMensal;
    }

    public void setValorMensal(BigDecimal valorMensal) {
        this.valorMensal = valorMensal;
    }

    public Integer getDuracaoMeses() {
        return duracaoMeses;
    }

    public void setDuracaoMeses(Integer duracaoMeses) {
        this.duracaoMeses = duracaoMeses;
    }

    public StatusPlano getStatus() {
        return status;
    }

    public void setStatus(StatusPlano status) {
        this.status = status;
    }
}
