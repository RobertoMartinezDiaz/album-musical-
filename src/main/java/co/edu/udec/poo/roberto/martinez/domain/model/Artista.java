package co.edu.udec.poo.roberto.martinez.domain.model;

public abstract class Artista {
    private String nombre;
    private String paisOrigen;
    private String estiloMusical;

    public Artista(String nombre, String paisOrigen, String estiloMusical) {
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
        this.estiloMusical = estiloMusical;
    }

    public abstract int getNumeroIntegrantes();

    public String getNombre() {
        return nombre;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public String getEstiloMusical() {
        return estiloMusical;
    }

    @Override
    public String toString() {
        return nombre + " | " + paisOrigen + " | " + estiloMusical;
    }
}