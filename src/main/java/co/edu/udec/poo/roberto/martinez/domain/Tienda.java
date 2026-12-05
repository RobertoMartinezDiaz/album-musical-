package co.edu.udec.poo.roberto.martinez.domain;

import co.edu.udec.poo.roberto.martinez.domain.model.Artista;
import co.edu.udec.poo.roberto.martinez.domain.model.CD;
import co.edu.udec.poo.roberto.martinez.domain.model.Coleccion;
import co.edu.udec.poo.roberto.martinez.domain.model.Compañia;
import co.edu.udec.poo.roberto.martinez.domain.model.Edicion;
import co.edu.udec.poo.roberto.martinez.domain.model.Obra;
import co.edu.udec.poo.roberto.martinez.domain.model.Pista;
import co.edu.udec.poo.roberto.martinez.domain.model.Venta;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tienda {
    private List<Obra> obras = new ArrayList<>();
    private List<Artista> artistas = new ArrayList<>();
    private List<Compañia> Compañias = new ArrayList<>();
    private List<Venta> ventas = new ArrayList<>();

    public void agregarObra(Obra obra) {
        if (buscarObra(obra.getClave()) != null) {
            throw new IllegalArgumentException("Ya existe una obra con esa clave");
        }
        obras.add(obra);
    }

    public void agregarArtista(Artista artista) {
        artistas.add(artista);
    }

    public void agregarCompañia(Compañia Compañia) {
        Compañias.add(Compañia);
    }

    public Obra buscarObra(String clave) {
        for (Obra o : obras) {
            if (o.getClave().equalsIgnoreCase(clave)) {
                return o;
            }
        }
        return null;
    }

    public Artista buscarArtista(String nombre) {
        for (Artista a : artistas) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                return a;
            }
        }
        return null;
    }

    public Compañia buscarCompañia(String nombre) {
        for (Compañia c : Compañias) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public void registrarEdicion(String clave, String nombreCompañia, LocalDate fecha) {
        Obra obra = buscarObra(clave);
        Compañia Compañia = buscarCompañia(nombreCompañia);
        if (obra == null || Compañia == null) {
            throw new IllegalArgumentException("La obra o la compañía no existe");
        }
        if (obra.getDerechosActuales() != Compañia) {
            throw new IllegalArgumentException("Solo edita la compañía que tiene los derechos");
        }
        Edicion edicion = new Edicion(obra, Compañia, fecha);
        obra.agregarEdicion(edicion);
        Compañia.agregarEdicion(edicion);
    }

    public void cambiarDerechos(String clave, String nombreCompañia) {
        Obra obra = buscarObra(clave);
        Compañia Compañia = buscarCompañia(nombreCompañia);
        if (obra == null || Compañia == null) {
            throw new IllegalArgumentException("La obra o la compañía no existe");
        }
        obra.setDerechosActuales(Compañia);
    }


    public void vender(String clave, int cantidad, LocalDate fecha) {
        Obra obra = buscarObra(clave);
        if (obra == null) {
            throw new IllegalArgumentException("La obra no existe");
        }
        obra.vender(cantidad);
        ventas.add(new Venta(obra, cantidad, fecha));
    }

    public List<CD> listarCdsDisponibles() {
        List<CD> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o instanceof CD && o.getExistencias() > 0) {
                resultado.add((CD) o);
            }
        }
        return resultado;
    }

    public List<Coleccion> coleccionesPorPvp() {
        List<Coleccion> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o instanceof Coleccion) {
                resultado.add((Coleccion) o);
            }
        }
        // ordenar de menor a mayor PVP
        for (int i = 0; i < resultado.size() - 1; i++) {
            for (int j = i + 1; j < resultado.size(); j++) {
                if (resultado.get(j).getPvp() < resultado.get(i).getPvp()) {
                    Coleccion temporal = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temporal);
                }
            }
        }
        return resultado;
    }

    public List<Obra> obrasDeArtista(String nombre) {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            for (Artista a : o.getArtistas()) {
                if (a.getNombre().equalsIgnoreCase(nombre)) {
                    resultado.add(o);
                    break;
                }
            }
        }
        return resultado;
    }

    public List<Obra> obrasPorGenero(String genero) {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o.getGenero().equalsIgnoreCase(genero)) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public List<Obra> obrasConCancion(String titulo) {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            boolean encontrada = false;
            for (CD cd : o.getCds()) {
                for (Pista p : cd.getPistas()) {
                    if (p.getTitulo().equalsIgnoreCase(titulo)) {
                        encontrada = true;
                    }
                }
            }
            if (encontrada) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public List<Obra> obrasEditadasPor(String nombreCompañia) {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            for (Edicion e : o.getEdiciones()) {
                if (e.getCompañia().getNombre().equalsIgnoreCase(nombreCompañia)) {
                    resultado.add(o);
                    break;
                }
            }
        }
        return resultado;
    }

    public List<Obra> obrasEditadasMasDeUnaVez() {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o.getEdiciones().size() > 1) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public List<Obra> alertasReposicion() {
        List<Obra> resultado = new ArrayList<>();
        for (Obra o : obras) {
            if (o.necesitaReposicion()) {
                resultado.add(o);
            }
        }
        return resultado;
    }

    public int totalExistencias() {
        int total = 0;
        for (Obra o : obras) {
            total = total + o.getExistencias();
        }
        return total;
    }

    public int vendidosEnPeriodo(LocalDate desde, LocalDate hasta) {
        int total = 0;
        for (Venta v : ventas) {
            if (!v.getFecha().isBefore(desde) && !v.getFecha().isAfter(hasta)) {
                total = total + v.getCantidad();
            }
        }
        return total;
    }

    public double pvpPromedio() {
        if (obras.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (Obra o : obras) {
            suma = suma + o.getPvp();
        }
        return suma / obras.size();
    }

    public List<Obra> getObras() {
        return obras;
    }

    public List<Artista> getArtistas() {
        return artistas;
    }

    public List<Compañia> getCompañias() {
        return Compañias;
    }

    public List<Venta> getVentas() {
        return ventas;
    }
}