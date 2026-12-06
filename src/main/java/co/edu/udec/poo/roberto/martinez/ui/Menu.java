package co.edu.udec.poo.roberto.martinez.ui;

import co.edu.udec.poo.roberto.martinez.domain.Tienda;
import co.edu.udec.poo.roberto.martinez.domain.model.Artista;
import co.edu.udec.poo.roberto.martinez.domain.model.ArtistaIndividual;
import co.edu.udec.poo.roberto.martinez.domain.model.CD;
import co.edu.udec.poo.roberto.martinez.domain.model.Coleccion;
import co.edu.udec.poo.roberto.martinez.domain.model.Compañia;
import co.edu.udec.poo.roberto.martinez.domain.model.Direccion;
import co.edu.udec.poo.roberto.martinez.domain.model.Edicion;
import co.edu.udec.poo.roberto.martinez.domain.model.Grupo;
import co.edu.udec.poo.roberto.martinez.domain.model.Obra;
import co.edu.udec.poo.roberto.martinez.domain.model.Pista;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private Tienda tienda = new Tienda();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=== TIENDA DE MÚSICA ===");
            System.out.println("1. Registrar compañía");
            System.out.println("2. Registrar artista");
            System.out.println("3. Registrar CD");
            System.out.println("4. Registrar colección");
            System.out.println("5. Registrar edición");
            System.out.println("6. Cambiar compañía con los derechos");
            System.out.println("7. Registrar venta");
            System.out.println("8. Consultas");
            System.out.println("0. Salir");
            try {
                opcion = leerInt("Opción: ");
                switch (opcion) {
                    case 1:
                        registrarCompañia();
                        break;
                    case 2:
                        registrarArtista();
                        break;
                    case 3:
                        registrarCd();
                        break;
                    case 4:
                        registrarColeccion();
                        break;
                    case 5:
                        registrarEdicion();
                        break;
                    case 6:
                        cambiarDerechos();
                        break;
                    case 7:
                        registrarVenta();
                        break;
                    case 8:
                        consultas();
                        break;
                    case 0:
                        System.out.println("Hasta luego");
                        break;
                    default:
                        System.out.println("Opción no válida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void registrarCompañia() {
        String nombre = leer("Nombre: ");
        String calle = leer("Calle: ");
        String numero = leer("Número: ");
        String codigoPostal = leer("Código postal: ");
        String paisSede = leer("País de la sede: ");
        Direccion direccion = new Direccion(calle, numero, codigoPostal);
        tienda.agregarCompañia(new Compañia(nombre, direccion, paisSede));
        System.out.println("Compañía registrada");
    }

    private void registrarArtista() {
        int tipo = leerInt("1 = Individual, 2 = Grupo: ");
        String nombre = leer("Nombre: ");
        String pais = leer("País de origen: ");
        String estilo = leer("Estilo musical: ");
        if (tipo == 1) {
            tienda.agregarArtista(new ArtistaIndividual(nombre, pais, estilo));
        } else {
            List<String> integrantes = new ArrayList<>();
            int cantidad = leerInt("Número de integrantes: ");
            for (int i = 1; i <= cantidad; i++) {
                integrantes.add(leer("Integrante " + i + ": "));
            }
            tienda.agregarArtista(new Grupo(nombre, pais, estilo, integrantes));
        }
        System.out.println("Artista registrado");
    }

    private void registrarCd() {
        String clave = leer("Clave única: ");
        String nombre = leer("Nombre: ");
        String genero = leer("Género: ");
        int numeroCd = leerInt("Número de CD (#cd): ");
        double pvp = leerDouble("PVP: ");
        int existencias = leerInt("Existencias: ");
        int minima = leerInt("Existencia mínima: ");
        Compañia Compañia = tienda.buscarCompañia(leer("Compañía con los derechos: "));
        if (Compañia == null) {
            throw new IllegalArgumentException("La compañía no existe");
        }
        List<Artista> artistas = leerArtistas();
        CD cd = new CD(clave, nombre, genero, existencias, minima, Compañia, numeroCd, pvp, artistas);
        int cantidadPistas = leerInt("Cantidad de pistas: ");
        for (int i = 1; i <= cantidadPistas; i++) {
            String titulo = leer("Título de la pista " + i + ": ");
            int segundos = leerInt("Duración en segundos: ");
            cd.agregarPista(new Pista(i, titulo, segundos));
        }
        tienda.agregarObra(cd);
        System.out.println("CD registrado");
    }

    private void registrarColeccion() {
        String clave = leer("Clave única: ");
        String nombre = leer("Nombre: ");
        String genero = leer("Género: ");
        String promotor = leer("Promotor: ");
        double pvp = leerDouble("PVP de la colección: ");
        double descuento = leerDouble("Descuento (%): ");
        int existencias = leerInt("Existencias: ");
        int minima = leerInt("Existencia mínima: ");
        Compañia Compañia = tienda.buscarCompañia(leer("Compañía con los derechos: "));
        if (Compañia == null) {
            throw new IllegalArgumentException("La compañía no existe");
        }
        List<CD> cds = new ArrayList<>();
        String[] claves = leer("Claves de los CD (separadas por coma): ").split(",");
        for (String c : claves) {
            Obra obra = tienda.buscarObra(c.trim());
            if (obra == null || !(obra instanceof CD)) {
                throw new IllegalArgumentException("No existe el CD: " + c.trim());
            }
            cds.add((CD) obra);
        }
        tienda.agregarObra(new Coleccion(clave, nombre, genero, existencias, minima,
                Compañia, promotor, pvp, descuento, cds));
        System.out.println("Colección registrada");
    }

    private List<Artista> leerArtistas() {
        List<Artista> lista = new ArrayList<>();
        String[] nombres = leer("Artistas (nombres separados por coma): ").split(",");
        for (String n : nombres) {
            Artista artista = tienda.buscarArtista(n.trim());
            if (artista == null) {
                throw new IllegalArgumentException("No existe el artista: " + n.trim());
            }
            lista.add(artista);
        }
        return lista;
    }

    private void registrarEdicion() {
        String clave = leer("Clave de la obra: ");
        String Compañia = leer("Compañía que edita: ");
        LocalDate fecha = LocalDate.parse(leer("Fecha (AAAA-MM-DD): "));
        tienda.registrarEdicion(clave, Compañia, fecha);
        System.out.println("Edición registrada");
    }

    private void cambiarDerechos() {
        String clave = leer("Clave de la obra: ");
        String Compañia = leer("Nueva compañía con los derechos: ");
        tienda.cambiarDerechos(clave, Compañia);
        System.out.println("Derechos actualizados");
    }

    private void registrarVenta() {
        String clave = leer("Clave de la obra: ");
        int cantidad = leerInt("Cantidad: ");
        LocalDate fecha = LocalDate.parse(leer("Fecha (AAAA-MM-DD): "));
        tienda.vender(clave, cantidad, fecha);
        Obra obra = tienda.buscarObra(clave);
        System.out.println("Venta registrada. Existencias: " + obra.getExistencias());
        if (obra.necesitaReposicion()) {
            System.out.println("ALERTA: hay que reponer " + obra.getNombre());
        }
    }

    private void consultas() {
        System.out.println("1. CD disponibles");
        System.out.println("2. Detalle de una colección");
        System.out.println("3. Colecciones ordenadas por PVP");
        System.out.println("4. Obras de un artista");
        System.out.println("5. Obras de un género");
        System.out.println("6. Obras con una canción");
        System.out.println("7. Existencias totales");
        System.out.println("8. Alertas de reposición");
        System.out.println("9. Artistas");
        System.out.println("10. Compañías");
        System.out.println("11. Ediciones de una obra");
        System.out.println("12. Unidades vendidas en un período");
        int consulta = leerInt("Consulta: ");
        switch (consulta) {
            case 1:
                mostrar(tienda.listarCdsDisponibles());
                break;
            case 2:
                detalleColeccion();
                break;
            case 3:
                mostrar(tienda.coleccionesPorPvp());
                break;
            case 4:
                mostrar(tienda.obrasDeArtista(leer("Artista: ")));
                break;
            case 5:
                mostrar(tienda.obrasPorGenero(leer("Género: ")));
                break;
            case 6:
                mostrar(tienda.obrasConCancion(leer("Título de la canción: ")));
                break;
            case 7:
                System.out.println("Total en existencia: " + tienda.totalExistencias());
                break;
            case 8:
                mostrar(tienda.alertasReposicion());
                break;
            case 9:
                mostrar(tienda.getArtistas());
                break;
            case 10:
                mostrar(tienda.getCompañias());
                break;
            case 11:
                edicionesDeObra();
                break;
            case 12:
                ventasEnPeriodo();
                break;
            default:
                System.out.println("Opción no válida");
        }
    }

    private void detalleColeccion() {
        Obra obra = tienda.buscarObra(leer("Clave de la colección: "));
        if (obra == null || !(obra instanceof Coleccion)) {
            System.out.println("No es una colección");
            return;
        }
        Coleccion coleccion = (Coleccion) obra;
        System.out.println(coleccion);
        System.out.println("Promotor: " + coleccion.getPromotor());
        System.out.println("Suma de PVP individuales: " + coleccion.getSumaPvpIndividuales());
        System.out.println("Precio con descuento: " + coleccion.getPrecioConDescuento());
        System.out.println("Total de pistas: " + coleccion.getTotalPistas());
        for (CD cd : coleccion.getCds()) {
            System.out.println(" - " + cd);
            for (Pista p : cd.getPistas()) {
                System.out.println("     " + p);
            }
        }
    }

    private void edicionesDeObra() {
        Obra obra = tienda.buscarObra(leer("Clave de la obra: "));
        if (obra == null) {
            System.out.println("La obra no existe");
            return;
        }
        for (Edicion e : obra.getEdiciones()) {
            System.out.println(e);
        }
        System.out.println("Derechos actuales: " + obra.getDerechosActuales().getNombre());
    }

    private void ventasEnPeriodo() {
        LocalDate desde = LocalDate.parse(leer("Desde (AAAA-MM-DD): "));
        LocalDate hasta = LocalDate.parse(leer("Hasta (AAAA-MM-DD): "));
        System.out.println("Unidades vendidas: " + tienda.vendidosEnPeriodo(desde, hasta));
    }

    private void mostrar(List<?> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay resultados");
        }
        for (Object o : lista) {
            System.out.println(o);
        }
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    private int leerInt(String mensaje) {
        return Integer.parseInt(leer(mensaje).trim());
    }

    private double leerDouble(String mensaje) {
        return Double.parseDouble(leer(mensaje).trim());
    }
}