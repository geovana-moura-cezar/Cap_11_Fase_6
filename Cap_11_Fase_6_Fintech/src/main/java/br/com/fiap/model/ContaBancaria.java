package br.com.fiap.model;

public class ContaBancaria {

    private long idContaBancaria;
    private String nomeBanco;
    private String numeroCartao;
    private double saldoAtual;
    private long idUsuario;

    public ContaBancaria(long idUsuario, String nomeBanco, String numeroCartao, double saldoAtual) {
        this.idUsuario = idUsuario;
        this.nomeBanco = nomeBanco;
        this.numeroCartao = numeroCartao;
        this.saldoAtual = saldoAtual;
    }

    public long getIdContaBancaria() {
        return idContaBancaria;
    }

    public long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNomeBanco() {
        return nomeBanco;
    }

    public void setNomeBanco(String nomeBanco) {
        this.nomeBanco = nomeBanco;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numerCartao) {
        this.numeroCartao = numerCartao;
    }

    public double getSaldoAtual() {
        return saldoAtual;
    }

    public void setSaldoAtual(double saldoAtual) {
        this.saldoAtual = saldoAtual;
    }
}
