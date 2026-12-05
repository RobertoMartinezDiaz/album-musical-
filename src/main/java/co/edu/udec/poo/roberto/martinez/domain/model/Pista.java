package co.edu.udec.poo.roberto.martinez.domain.model;

public class Pista {
    private final int numero;
    private final String titulo;
    private final int duracionSegundos;

    public Pista(int numero, String titulo, int duracionSegundos) {
        this.numero = numero;
        this.titulo = titulo;
        this.duracionSegundos = duracionSegundos;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    @Override
    public String toString() {
        return numero + ". " + titulo + " (" + duracionSegundos + " s)";
    }
}