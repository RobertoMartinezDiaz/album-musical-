package co.edu.udec.poo.roberto.martinez.domain.model;

import java.time.LocalDate;

public class Venta {
    private LocalDate fecha;
    private int cantidad;
    private Obra obra;

    public Venta(Obra obra, int cantidad, LocalDate fecha) {
        this.obra = obra;
        this.cantidad = cantidad;
        this.fecha = fecha;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Obra getObra() {
        return obra;
    }

    @Override
    public String toString() {
        return fecha + " | " + obra.getNombre() + " x" + cantidad;
    }
}