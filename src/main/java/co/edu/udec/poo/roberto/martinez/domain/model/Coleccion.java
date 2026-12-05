package co.edu.udec.poo.roberto.martinez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Coleccion extends Obra {
    private final String promotor;
    private final double pvp;
    private final double descuento; // porcentaje
    private final List<CD> cds;

    public Coleccion(String clave, String nombre, String genero, int existencias, int existenciaMinima,
                     Compañia derechos, String promotor, double pvp, double descuento, List<CD> cds) {
        super(clave, nombre, genero, existencias, existenciaMinima, derechos);
        this.promotor = promotor;
        this.pvp = pvp;
        this.descuento = descuento;
        this.cds = cds;
    }

    public double getSumaPvpIndividuales() {
        double suma = 0;
        for (CD cd : cds) {
            suma = suma + cd.getPvp();
        }
        return suma;
    }

    public double getPrecioConDescuento() {
        return pvp - (pvp * descuento / 100);
    }

    @Override
    public double getPvp() {
        return pvp;
    }

    @Override
    public int getTotalPistas() {
        int total = 0;
        for (CD cd : cds) {
            total = total + cd.getTotalPistas();
        }
        return total;
    }

    @Override
    public int getDuracionTotal() {
        int total = 0;
        for (CD cd : cds) {
            total = total + cd.getDuracionTotal();
        }
        return total;
    }

    @Override
    public List<Artista> getArtistas() {
        List<Artista> lista = new ArrayList<>();
        for (CD cd : cds) {
            for (Artista a : cd.getArtistas()) {
                if (!lista.contains(a)) {
                    lista.add(a);
                }
            }
        }
        return lista;
    }

    @Override
    public List<CD> getCds() {
        return cds;
    }

    public String getPromotor() {
        return promotor;
    }

    public double getDescuento() {
        return descuento;
    }
}