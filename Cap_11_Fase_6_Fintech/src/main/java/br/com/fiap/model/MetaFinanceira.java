package br.com.fiap.model;

import java.time.LocalDate;

public class MetaFinanceira {

    private long idMetaFinanceira;
    private String nome;
    private String descricao;
    private double valorObjetivo;
    private double valorAtual;
    private LocalDate dataLimite;
    private long idUsuario;

    public MetaFinanceira(String nome, double valorObjetivo, double valorAtual, long idUsuario) {
        this.nome = nome;
        this.valorObjetivo = valorObjetivo;
        this.valorAtual = valorAtual;
        this.idUsuario = idUsuario;
    }


    public MetaFinanceira(String nome, double valorObjetivo, double valorAtual, long idUsuario, String descricao) {
        this.nome = nome;
        this.valorObjetivo = valorObjetivo;
        this.valorAtual = valorAtual;
        this.idUsuario = idUsuario;
        this.descricao = descricao;
    }

    public MetaFinanceira(String nome, double valorObjetivo, double valorAtual, long idUsuario, LocalDate dataLimite) {
        this.nome = nome;
        this.valorObjetivo = valorObjetivo;
        this.valorAtual = valorAtual;
        this.idUsuario = idUsuario;
        this.dataLimite = dataLimite;
    }

    public MetaFinanceira(String nome, double valorObjetivo, double valorAtual, long idUsuario, LocalDate dataLimite, String descricao) {
        this.nome = nome;
        this.valorObjetivo = valorObjetivo;
        this.valorAtual = valorAtual;
        this.idUsuario = idUsuario;
        this.dataLimite = dataLimite;
        this.descricao = descricao;
    }


    public long getIdMetaFinanceira() {
        return idMetaFinanceira;
    }

    public LocalDate getDataLimite() {
        return dataLimite;
    }

    public void setDataLimite(LocalDate dataLimite) {
        this.dataLimite = dataLimite;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorAtual() {
        return valorAtual;
    }

    public void setValorAtual(double valorAtual) {
        this.valorAtual = valorAtual;
    }

    public double getValorObjetivo() {
        return valorObjetivo;
    }

    public void setValorObjetivo(double valorObjetivo) {
        this.valorObjetivo = valorObjetivo;
    }
}
