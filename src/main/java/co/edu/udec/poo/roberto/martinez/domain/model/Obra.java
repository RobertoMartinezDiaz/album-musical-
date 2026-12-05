package co.edu.udec.poo.roberto.martinez.domain.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Obra {
    private final String clave;
    private final String nombre;
    private final String genero;
    private int existencias;
    private final int existenciaMinima;
    private Compañia derechosActuales;
    private final List<Edicion> ediciones = new ArrayList<>();

    public Obra(String clave, String nombre, String genero, int existencias,
                int existenciaMinima, Compañia derechosActuales) {
        this.clave = clave;
        this.nombre = nombre;
        this.genero = genero;
        this.existencias = existencias;
        this.existenciaMinima = existenciaMinima;
        this.derechosActuales = derechosActuales;
    }

    public abstract double getPvp();

    public abstract int getDuracionTotal();

    public abstract int getTotalPistas();

    public abstract List<Artista> getArtistas();

    public abstract List<CD> getCds();

    public boolean necesitaReposicion() {
        return existencias <= existenciaMinima;
    }

    public void vender(int cantidad) {
        if (cantidad <= 0 || cantidad > existencias) {
            throw new IllegalArgumentException("Cantidad no válida. Existencias: " + existencias);
        }
        existencias = existencias - cantidad;
    }

    public void agregarEdicion(Edicion edicion) {
        ediciones.add(edicion);
    }

    public String getClave() {
        return clave;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public int getExistencias() {
        return existencias;
    }

    public int getExistenciaMinima() {
        return existenciaMinima;
    }

    public Compañia getDerechosActuales() {
        return derechosActuales;
    }

    public void setDerechosActuales(Compañia derechosActuales) {
        this.derechosActuales = derechosActuales;
    }

    public List<Edicion> getEdiciones() {
        return ediciones;
    }

    @Override
    public String toString() {
        return clave + " | " + nombre + " | " + genero + " | PVP: " + getPvp()
                + " | Existencias: " + existencias;
    }
}