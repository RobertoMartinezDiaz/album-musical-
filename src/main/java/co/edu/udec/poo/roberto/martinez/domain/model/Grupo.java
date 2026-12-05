package co.edu.udec.poo.roberto.martinez.domain.model;

import java.util.List;

public class Grupo extends Artista {
    private final List<String> integrantes;

    public Grupo(String nombre, String paisOrigen, String estiloMusical, List<String> integrantes) {
        super(nombre, paisOrigen, estiloMusical);
        this.integrantes = integrantes;
    }

    @Override
    public int getNumeroIntegrantes() {
        return integrantes.size();
    }

    public List<String> getIntegrantes() {
        return integrantes;
    }

    @Override
    public String toString() {
        return super.toString() + " | Integrantes: " + integrantes;
    }
}