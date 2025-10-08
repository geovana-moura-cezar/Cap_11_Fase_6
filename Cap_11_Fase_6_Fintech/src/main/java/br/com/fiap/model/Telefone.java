package br.com.fiap.model;

public class Telefone {
    private long idTelefone;
    private String ddi;
    private String ddd;
    private String numero;
    private long idUsuario;

    public Telefone(String ddd, long idTelefone, long idUsuario, String numero) {
        this.ddd = ddd;
        this.idTelefone = idTelefone;
        this.idUsuario = idUsuario;
        this.numero = numero;
    }

    public Telefone(String ddd, String ddi, long idTelefone, long idUsuario, String numero) {
        this.ddd = ddd;
        this.ddi = ddi;
        this.idTelefone = idTelefone;
        this.idUsuario = idUsuario;
        this.numero = numero;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getDdi() {
        return ddi;
    }

    public void setDdi(String ddi) {
        this.ddi = ddi;
    }

    public long getIdTelefone() {
        return idTelefone;
    }

    public void setIdTelefone(long idTelefone) {
        this.idTelefone = idTelefone;
    }

    public long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
}
