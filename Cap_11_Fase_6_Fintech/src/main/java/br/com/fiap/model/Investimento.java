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

    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
    }

    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, String tipoInvestimento) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.tipoInvestimento = tipoInvestimento;
    }

    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, String tipoInvestimento, double valorAtual) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.tipoInvestimento = tipoInvestimento;
        this.valorAtual = valorAtual;
    }

    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, String tipoInvestimento, double valorAtual, int qtdCotas, double valorCota) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.tipoInvestimento = tipoInvestimento;
        this.valorAtual = valorAtual;
        this.qtdCotas = qtdCotas;
        this.valorCota = valorCota;
    }

    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, String tipoInvestimento, double valorAtual, double rendimentoPercentual) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.tipoInvestimento = tipoInvestimento;
        this.valorAtual = valorAtual;
        this.rendimentoPercentual = rendimentoPercentual;
    }


    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, double rendimentoPercentual) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.rendimentoPercentual = rendimentoPercentual;
    }

    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, int qtdCotas, double valorCota) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.qtdCotas = qtdCotas;
        this.valorCota = valorCota;
    }

    public Investimento(String nome, double valorAplicado, LocalDate dataAplicacao, long idUsuario, String tipoInvestimento, LocalDate vencimento, double rendimentoPercentual) {
        this.nome = nome;
        this.valorAplicado = valorAplicado;
        this.dataAplicacao = dataAplicacao;
        this.idUsuario = idUsuario;
        this.tipoInvestimento = tipoInvestimento;
        this.vencimento = vencimento;
        this.rendimentoPercentual = rendimentoPercentual;
    }

    public long getIdInvestimento() {
        return idInvestimento;
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }

    public void setDataAplicacao(LocalDate dataAplicacao) {
        this.dataAplicacao = dataAplicacao;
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