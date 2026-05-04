package Ejercicio4;

import java.time.LocalDate;
import java.util.Arrays;

public class Venta {
    private int id;
    private static int ultimoId = 0;
    private double totalArticulo;
    private double descuento;
    private double total;
    private LocalDate fechaVenta;
    Cliente cliente;
    Articulo[] articulos;

    public Venta(Cliente cliente){
        ultimoId++;
        this.id = ultimoId;
        totalArticulo = 0;
        descuento = 0;
        this.cliente = cliente;
        this.articulos = new Articulo[0];
        fechaVenta = LocalDate.now();
    }

    public boolean incluirArticulo(Articulo articulo) {
        boolean estado = (articulo.getEstado() == Estado.EN_VENTA);
        if (estado){
            articulos = Arrays.copyOf(articulos, articulos.length + 1);
            articulos[articulos.length - 1] = articulo;
            totalArticulo += articulo.precio();
        }

        return estado;
    }

    public boolean contieneArticulo(Articulo articulo) {
        boolean contiene = false;
        int i = 0;
        while (!contiene && i < articulos.length) {
            contiene = articulo.equals(articulos[i]);
            i++;
        }
        return contiene;
    }

    private void calcularTotal(){
        for (int i = 0; i < articulos.length; i++){
            this.total += articulos[i].precio();
        }
    }

    private void marcarVendidos(){
        for (int i = 0; i < articulos.length; i++){
            articulos[i].setEstado(Estado.VENDIDO);
        }
    }

    /**
     * calcula el descuento de la venta a partir del cliente
     */
    public void descuentoCliente(){

        double descuento = cliente.getDescuento();
        if (descuento < totalArticulo) {
            cliente.setDescuento(0);
        } else {
            descuento = totalArticulo;
            cliente.setDescuento(descuento-totalArticulo);
        }
    }

    public double getTotal(){
        this.total= this.totalArticulo- this.descuento;
        return total;
    }

    @Override
    public String toString(){
        return  "VENTA ID: " + id + "\n" + "---> LISTA DE ARTÍCULOS\n"
                + Arrays.toString(articulos) + "\n" +
                "---> COMPRADOR" + "\n" + cliente.toString() + "\n" +
                "---> DESGLOSE TOTAL" + "\n" +
                "Total artículos: " + totalArticulo + "\n" +
                "Descuento aplicado: " + descuento + "\n" +
                "Total venta: " + this.getTotal() + "\n" +
                "---> FECHA" +  fechaVenta + "\n";
    }


}
