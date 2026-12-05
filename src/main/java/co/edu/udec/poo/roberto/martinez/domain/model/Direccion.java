package co.edu.udec.poo.roberto.martinez.domain.model;

public class Direccion {
    private String calle;
    private String numero;
    private String codigoPostal;

    public Direccion(String calle, String numero, String codigoPostal) {
        this.calle = calle;
        this.numero = numero;
        this.codigoPostal = codigoPostal;
    }

    public String getCalle() {
        return calle;
    }

    public String getNumero() {
        return numero;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    @Override
    public String toString() {
        return calle + " " + numero + ", CP " + codigoPostal;
    }
}