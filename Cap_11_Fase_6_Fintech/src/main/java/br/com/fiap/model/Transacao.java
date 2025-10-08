package br.com.fiap.model;

import java.time.LocalDate;

public class Transacao {

    private long idTransacao;
    private String nome;
    private double valor;
    private LocalDate dataMovimento;
    private LocalDate vencimento;
    private String descricao;
    private long idCategoria;
    private long idUsuario;

    public Transacao(long idTransacao, String nome, double valor, LocalDate dataMovimento, long idUsuario, long idCategoria) {
        this.idTransacao = idTransacao;
        this.nome = nome;
        this.valor = valor;
        this.dataMovimento = dataMovimento;
        this.idUsuario = idUsuario;
        this.idCategoria = idCategoria;
    }

    public Transacao(double valor, String nome, long idUsuario, long idTransacao, long idCategoria, String descricao, LocalDate dataMovimento) {
        this.valor = valor;
        this.nome = nome;
        this.idUsuario = idUsuario;
        this.idTransacao = idTransacao;
        this.idCategoria = idCategoria;
        this.descricao = descricao;
        this.dataMovimento = dataMovimento;
    }

    public Transacao(LocalDate dataMovimento, long idCategoria, long idTransacao, long idUsuario, String nome, double valor, LocalDate vencimento) {
        this.dataMovimento = dataMovimento;
        this.idCategoria = idCategoria;
        this.idTransacao = idTransacao;
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.valor = valor;
        this.vencimento = vencimento;
    }

    public Transacao(LocalDate dataMovimento, String descricao, long idCategoria, long idTransacao, long idUsuario, String nome, double valor, LocalDate vencimento) {
        this.dataMovimento = dataMovimento;
        this.descricao = descricao;
        this.idCategoria = idCategoria;
        this.idTransacao = idTransacao;
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.valor = valor;
        this.vencimento = vencimento;
    }

    public LocalDate getDataMovimento() {
        return dataMovimento;
    }

    public void setDataMovimento(LocalDate dataMovimento) {
        this.dataMovimento = dataMovimento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public long getIdTransacao() {
        return idTransacao;
    }

    public void setIdTransacao(long idTransacao) {
        this.idTransacao = idTransacao;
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

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDate getVencimento() {
        return vencimento;
    }

    public void setVencimento(LocalDate vencimento) {
        this.vencimento = vencimento;
    }
}
