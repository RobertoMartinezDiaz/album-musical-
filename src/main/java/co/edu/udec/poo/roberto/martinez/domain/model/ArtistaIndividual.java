package co.edu.udec.poo.roberto.martinez.domain.model;

public class ArtistaIndividual extends Artista {

    public ArtistaIndividual(String nombre, String paisOrigen, String estiloMusical) {
        super(nombre, paisOrigen, estiloMusical);
    }

    @Override
    public int getNumeroIntegrantes() {
        return 1;
    }
}