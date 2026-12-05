package co.edu.udec.poo.roberto.martinez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class CD extends Obra {
    private final int numeroCd;
    private final double pvp;
    private final List<Pista> pistas = new ArrayList<>();
    private final List<Artista> artistas;

    public CD(String clave, String nombre, String genero, int existencias, int existenciaMinima,
              Compañia derechos, int numeroCd, double pvp, List<Artista> artistas) {
        super(clave, nombre, genero, existencias, existenciaMinima, derechos);
        this.numeroCd = numeroCd;
        this.pvp = pvp;
        this.artistas = artistas;
    }

    public void agregarPista(Pista pista) {
        pistas.add(pista);
    }

    @Override
    public double getPvp() {
        return pvp;
    }

    @Override
    public int getTotalPistas() {
        return pistas.size();
    }

    @Override
    public int getDuracionTotal() {
        int total = 0;
        for (Pista p : pistas) {
            total = total + p.getDuracionSegundos();
        }
        return total;
    }

    @Override
    public List<Artista> getArtistas() {
        return artistas;
    }

    @Override
    public List<CD> getCds() {
        List<CD> lista = new ArrayList<>();
        lista.add(this);
        return lista;
    }

    public int getNumeroCd() {
        return numeroCd;
    }

    public List<Pista> getPistas() {
        return pistas;
    }
}