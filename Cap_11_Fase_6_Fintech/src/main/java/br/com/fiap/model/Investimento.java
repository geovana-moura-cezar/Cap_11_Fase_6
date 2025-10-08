package br.com.fiap.model;

import java.time.LocalDate;

public class Investimento {

    private long idInvestimento;
    private String nome;
    private String tipoInvestimento;
    private double valorAplicado;
    private double valorAtual;
    private double valorCota;
    private int qtdCotas;
    private double rendimentoPercentual;
    private LocalDate dataAplicacao;
    private LocalDate vencimento;
    private long idUsuario;

    public Investimento() {
        super();
    }

    public Investimento(long idInvestimento, String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario) {
        this.idInvestimento = idInvestimento;
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
    }

    public Investimento(long idInvestimento, String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, double rendimentoPercentual) {
        this.idInvestimento = idInvestimento;
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.rendimentoPercentual = rendimentoPercentual;
    }

    public Investimento(long idInvestimento, String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, String tipoInvestimento) {
        this.idInvestimento = idInvestimento;
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.tipoInvestimento = tipoInvestimento;
    }

    public Investimento(long idInvestimento, String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, String tipoInvestimento, int qtdCotas, double valorCota) {
        this.idInvestimento = idInvestimento;
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.tipoInvestimento = tipoInvestimento;
        this.qtdCotas = qtdCotas;
        this.valorCota = valorCota;
    }

    public Investimento(LocalDate dataAplicacao, long idInvestimento, long idUsuario, String nome, int qtdCotas, double rendimentoPercentual, String tipoInvestimento, double valorAplicado, double valorAtual, double valorCota, LocalDate vencimento) {
        this.dataAplicacao = dataAplicacao;
        this.idInvestimento = idInvestimento;
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.qtdCotas = qtdCotas;
        this.rendimentoPercentual = rendimentoPercentual;
        this.tipoInvestimento = tipoInvestimento;
        this.valorAplicado = valorAplicado;
        this.valorAtual = valorAtual;
        this.valorCota = valorCota;
        this.vencimento = vencimento;
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }

    public void setDataAplicacao(LocalDate dataAplicacao) {
        this.dataAplicacao = dataAplicacao;
    }

    public long getIdInvestimento() {
        return idInvestimento;
    }

    public void setIdInvestimento(long idInvestimento) {
        this.idInvestimento = idInvestimento;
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

    public int getQtdCotas() {
        return qtdCotas;
    }

    public void setQtdCotas(int qtdCotas) {
        this.qtdCotas = qtdCotas;
    }

    public double getRendimentoPercentual() {
        return rendimentoPercentual;
    }

    public void setRendimentoPercentual(double rendimentoPercentual) {
        this.rendimentoPercentual = rendimentoPercentual;
    }

    public String getTipoInvestimento() {
        return tipoInvestimento;
    }

    public void setTipoInvestimento(String tipoInvestimento) {
        this.tipoInvestimento = tipoInvestimento;
    }

    public double getValorAplicado() {
        return valorAplicado;
    }

    public void setValorAplicado(double valorAplicado) {
        this.valorAplicado = valorAplicado;
    }

    public double getValorAtual() {
        return valorAtual;
    }

    public void setValorAtual(double valorAtual) {
        this.valorAtual = valorAtual;
    }

    public double getValorCota() {
        return valorCota;
    }

    public void setValorCota(double valorCota) {
        this.valorCota = valorCota;
    }

    public LocalDate getVencimento() {
        return vencimento;
    }

    public void setVencimento(LocalDate vencimento) {
        this.vencimento = vencimento;
    }
}