package br.com.fiap.fintech.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "T_DESPESAS")
public class Despesas {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "despesas_seq")
    @SequenceGenerator(
            name = "despesas_seq",
            sequenceName = "SEQ_T_DESPESAS",
            allocationSize = 1
    )
    @Column(name = "ID_DESPESA")
    private Long id;

    @Column(name = "DATA_DESPESA", nullable = false)
    private LocalDate dataDespesa;

    @Column(name = "VALOR", nullable = false)
    private Double valor;

    @Column(name = "DESCRICAO", length = 200, nullable = false)
    private String descricao;

    @Column(name = "ID_USUARIO", nullable = false)
    private Long idUsuario;

    public Despesas() {}


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataDespesa() {
        return dataDespesa;
    }
    public void setDataDespesa(LocalDate dataDespesa) {
        this.dataDespesa = dataDespesa;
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

    public Long getIdUsuario() {
        return idUsuario;
    }
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
}
