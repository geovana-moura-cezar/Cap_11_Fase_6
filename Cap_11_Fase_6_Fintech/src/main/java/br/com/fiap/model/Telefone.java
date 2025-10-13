package br.com.fiap.model;

public class Telefone {
    private long idTelefone;
    private String ddi;
    private String ddd;
    private String numero;
    private long idUsuario;

    public Telefone(String ddi, String ddd, String numero, long idUsuario) {
        this.ddi = ddi;
        this.ddd = ddd;
        this.numero = numero;
        this.idUsuario = idUsuario;
    }

    public Telefone(String ddd, String numero, long idUsuario) {
        this.ddd = ddd;
        this.numero = numero;
        this.idUsuario = idUsuario;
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
