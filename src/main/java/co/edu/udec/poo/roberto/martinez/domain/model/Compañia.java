package co.edu.udec.poo.roberto.martinez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Compañia {
    private String nombre;
    private String paisSede;
    private Direccion direccion;
    private List<Edicion> ediciones = new ArrayList<>();

    public Compañia(String nombre, Direccion direccion, String paisSede) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.paisSede = paisSede;
    }

    public void agregarEdicion(Edicion edicion) {
        ediciones.add(edicion);
    }

    public String getNombre() {
        return nombre;
    }

    public String getPaisSede() {
        return paisSede;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public List<Edicion> getEdiciones() {
        return ediciones;
    }

    @Override
    public String toString() {
        return nombre + " | " + direccion + " | Sede: " + paisSede;
    }
}