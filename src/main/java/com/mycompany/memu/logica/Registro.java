package com.mycompany.memu.logica;

public class Registro {
    String fecha;
    String tipo;
    String numero;
    String asunto;
    String remitente;
    String destinatario;
    String archivo;

    public Registro(String fecha, String tipo, String numero, String asunto, String remitente, String destinatario, String archivo) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.numero = numero;
        this.asunto = asunto;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.archivo = archivo;
    }

    public Registro() {
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getRemitente() {
        return remitente;
    }

    public void setRemitente(String remitente) {
        this.remitente = remitente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }
}
