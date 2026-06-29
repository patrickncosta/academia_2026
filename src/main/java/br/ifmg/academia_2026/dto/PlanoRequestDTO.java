package br.ifmg.academia_2026.dto;

import br.ifmg.academia_2026.constants.StatusPlano;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class PlanoRequestDTO {

    @Schema(example = "Plano Mensal")
    @NotBlank(message = "nome e obrigatorio")
    @Size(min = 2, max = 100, message = "nome deve ter entre 2 e 100 caracteres")
    private String nome;

    @Schema(example = "Acesso livre a musculacao por 30 dias")
    private String descricao;

    @Schema(example = "99.90")
    @NotNull(message = "valor mensal e obrigatorio")
    @Positive(message = "valor mensal deve ser positivo")
    private BigDecimal valorMensal;

    @Schema(example = "1")
    @NotNull(message = "duracao em meses e obrigatoria")
    @Positive(message = "duracao em meses deve ser positiva")
    private Integer duracaoMeses;

    @Schema(example = "ATIVO", allowableValues = {"ATIVO", "INATIVO"})
    private StatusPlano status;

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
