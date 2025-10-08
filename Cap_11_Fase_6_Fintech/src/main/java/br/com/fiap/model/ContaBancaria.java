package br.com.fiap.model;

public class ContaBancaria {

    private long idConta;
    private String nomeBanco;
    private String numerCartao;
    private double saldoAtual;
    private long idUsuario;

    public ContaBancaria(long idConta, long idUsuario, String nomeBanco, String numerCartao, double saldoAtual) {
        this.idConta = idConta;
        this.idUsuario = idUsuario;
        this.nomeBanco = nomeBanco;
        this.numerCartao = numerCartao;
        this.saldoAtual = saldoAtual;
    }

    public long getIdConta() {
        return idConta;
    }

    public void setIdConta(long idConta) {
        this.idConta = idConta;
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

    public String getNumerCartao() {
        return numerCartao;
    }

    public void setNumerCartao(String numerCartao) {
        this.numerCartao = numerCartao;
    }

    public double getSaldoAtual() {
        return saldoAtual;
    }

    public void setSaldoAtual(double saldoAtual) {
        this.saldoAtual = saldoAtual;
    }
}
