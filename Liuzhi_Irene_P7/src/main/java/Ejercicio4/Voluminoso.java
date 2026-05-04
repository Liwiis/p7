package Ejercicio4;

import java.time.LocalDate;

public class Voluminoso extends Articulo{
    private double ancho;
    private double alto;
    private double largo;
    private double peso;

    public Voluminoso(String descripcion, int origen, double precioCompra, LocalDate fechaCompra,
                      double peso, double alto, double largo, double ancho) {
        super(descripcion, origen, precioCompra, fechaCompra, TipoArticulo.VOLUMINOSO);
        this.ancho = ancho;
        this.alto = alto;
        this.largo = largo;
        this.peso = peso;
    }

    public Voluminoso(String descripcion, int origen, double precioCompra, LocalDate fechaCompra,
                      double peso) {
        super(descripcion, origen, precioCompra, fechaCompra, TipoArticulo.VOLUMINOSO);
        this.peso = peso;
    }

    public double extras(){
        return this.precioCompra * 0.2 + gastosEnvio();
    }

    public double gastosEnvio(){
        double gastosEnvio;
        if (this.peso > 100 || ancho > 3 || alto > 3 || largo > 3) {
            gastosEnvio = 80;
        } else {
            gastosEnvio = 20;
        }
        return gastosEnvio;
    }

    @Override
    public String toString(){
        return super.toString() + "\n" +
                "Dimensiones: " + alto + "x" + ancho + "x" + alto + "m\n" +
                "Peso: " + peso;
    }




}
