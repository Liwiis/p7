package Ejercicio4;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Articulo {
    private int id;
    private static int ultimoId = 0;
    private Estado estado;
    private String descripcion;
    protected int origen;
    protected double precioCompra;
    private LocalDate fechaCompra;
    private TipoArticulo tipo;

    public Articulo(String descripcion, int origen, double precioCompra,
                    LocalDate fechaCompra, TipoArticulo tipo) {
        this.descripcion = descripcion;
        this.origen = origen;
        this.precioCompra = precioCompra;
        this.fechaCompra = fechaCompra;
        this.tipo = tipo;
        ultimoId++;
        this.id = ultimoId;
        this.estado = Estado.EN_VENTA;
    }

    public double precio(){
        return this.precioCompra + extras();
    }

    public abstract double extras();

    public void setEstado(Estado estado){
        this.estado = estado;
    }

    public int getId(){
        return this.id;
    }

    public TipoArticulo getTipo(){
        return this.tipo;
    }

    public String getDescripcion(){
        return this.descripcion;
    }

    public Estado getEstado(){
        return this.estado;
    }

    @Override
    public boolean equals(Object otro){
        Articulo otro1 = (Articulo)otro;
        return this.tipo == otro1.tipo && this.descripcion.equals(otro1.descripcion) && this.origen == otro1.origen;
    }

    @Override
    public String toString() {
        return "ARTÍCULO ID: " + this.id + "\n" +
                "Descripción: " + this.descripcion + "\n" +
                "Origen: " + this.origen + "\n" +
                "Tipo: " + this.tipo + "\n" +
                "Estado: " + this.estado + "\n" +
                "Precio de compra: " + this.precioCompra + "\n" +
                "Fecha compra: " + this.fechaCompra;
    }
}
