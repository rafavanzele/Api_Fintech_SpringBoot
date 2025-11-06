package br.com.fiap.fintech.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "T_INVESTIMENTO")
public class Investimento {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "investimento_seq")
    @SequenceGenerator(
            name = "investimento_seq",
            sequenceName = "SEQ_T_INVESTIMENTO",
            allocationSize = 1
    )
    @Column(name = "ID_INVESTIMENTO")
    private Long id;

    @Column(name = "ID_USUARIO", nullable = false)
    private Long idUsuario;

    @Column(name = "TIPO_INVESTIMENTO", nullable = false, length = 100)
    private String tipoInvestimento;

    @Column(name = "DATA_INVESTIMENTO", nullable = false)
    private LocalDate dataInvestimento;

    @Column(name = "VALOR", nullable = false)
    private Double valor;

    @Column(name = "DESCRICAO", length = 200) // opcional
    private String descricao;

    public Investimento() {}

    public Long getId() {
        return id;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTipoInvestimento() {
        return tipoInvestimento;
    }

    public void setTipoInvestimento(String tipoInvestimento) {
        this.tipoInvestimento = tipoInvestimento;
    }

    public LocalDate getDataInvestimento() {
        return dataInvestimento;
    }

    public void setDataInvestimento(LocalDate dataInvestimento) {
        this.dataInvestimento = dataInvestimento;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
