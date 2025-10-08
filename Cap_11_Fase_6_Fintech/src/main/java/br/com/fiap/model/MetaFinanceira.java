package br.com.fiap.model;

import java.time.LocalDate;

public class MetaFinanceira {

    private long idMeta;
    private String nome;
    private String descricao;
    private double valorObjetivo;
    private double valorAtual;
    private LocalDate dataLimite;
    private long idUsuario;

    public MetaFinanceira(long idMeta, String nome, double valorObjetivo, double valorAtual, long idUsuario) {
        this.idMeta = idMeta;
        this.nome = nome;
        this.valorObjetivo = valorObjetivo;
        this.valorAtual = valorAtual;
        this.idUsuario = idUsuario;
    }

    public MetaFinanceira(double valorObjetivo, double valorAtual, String nome, long idUsuario, long idMeta, String descricao) {
        this.valorObjetivo = valorObjetivo;
        this.valorAtual = valorAtual;
        this.nome = nome;
        this.idUsuario = idUsuario;
        this.idMeta = idMeta;
        this.descricao = descricao;
    }

    public MetaFinanceira(LocalDate dataLimite, long idMeta, long idUsuario, String nome, double valorAtual, double valorObjetivo) {
        this.dataLimite = dataLimite;
        this.idMeta = idMeta;
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.valorAtual = valorAtual;
        this.valorObjetivo = valorObjetivo;
    }

    public MetaFinanceira(LocalDate dataLimite, String descricao, long idMeta, long idUsuario, String nome, double valorAtual, double valorObjetivo) {
        this.dataLimite = dataLimite;
        this.descricao = descricao;
        this.idMeta = idMeta;
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.valorAtual = valorAtual;
        this.valorObjetivo = valorObjetivo;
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

    public long getIdMeta() {
        return idMeta;
    }

    public void setIdMeta(long idMeta) {
        this.idMeta = idMeta;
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
