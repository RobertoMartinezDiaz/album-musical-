package co.edu.udec.poo.roberto.martinez.domain.model;

import java.time.LocalDate;

public class Edicion {
    private final LocalDate fecha;
    private final Obra obra;
    private final Compañia Compañia;

    public Edicion(Obra obra, Compañia Compañia, LocalDate fecha) {
        this.obra = obra;
        this.Compañia = Compañia;
        this.fecha = fecha;
    }

    public int getNumeroCds() {
        return obra.getCds().size();
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Obra getObra() {
        return obra;
    }

    public Compañia getCompañia() {
        return Compañia;
    }

    @Override
    public String toString() {
        return obra.getNombre() + " | " + Compañia.getNombre() + " | " + fecha
                + " | CDs: " + getNumeroCds();
    }
}
