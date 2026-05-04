package Ejercicio4;

import java.util.Arrays;

public class Tienda {

    private Cliente[] clientes;
    private Articulo[] articulos;
    private Venta[] ventas;

    public Tienda() {
        clientes = new Cliente[0];
        articulos = new Articulo[0];
        ventas = new Venta[0];
    }

    public boolean registrarArticulo(Articulo articulo){
        boolean resultado = this.articuloRegistrado(articulo);
        if (resultado){
            this.articulos = Arrays.copyOf(this.articulos, this.articulos.length + 1);
            this.articulos[this.articulos.length-1] = articulo;
        }
        return resultado;
    }

    public void registrarVenta(Venta venta) {
        this.ventas = Arrays.copyOf(this.ventas, this.ventas.length + 1);
        this.ventas[this.ventas.length-1] = venta;
    }

    public boolean articuloRegistrado(Articulo articulo){
        boolean resultado = articulos.length == 0;
        int i = 0;
        while(!resultado && i < articulos.length){
            resultado = articulos[i].equals(articulo);
            i++;
        }
        return resultado;
    }

    public boolean registrarCliente(Cliente cliente){
        boolean resultado = this.clienteRegistrado(cliente);
        if (resultado){
            this.clientes = Arrays.copyOf(this.clientes, this.clientes.length + 1);
            this.clientes[this.clientes.length-1] = cliente;
        }
        return resultado;
    }

    public boolean clienteRegistrado(Cliente cliente){
        boolean resultado = clientes.length == 0;
        int i = 0;
        while(!resultado && i < clientes.length){
            resultado = this.clientes[i].equals(cliente);
            i++;
        }
        return resultado;
    }

    public Articulo buscarArticuloPorId(int id) {
        Articulo resultado = null;
        int i = 0;
        if (articulos.length > 0) {
            while (articulos[i].getId() != id && i < articulos.length) {
                i++;
            }
            if (articulos[i].getId() == id) {
                resultado = articulos[i];
            }
        }
        return resultado;
    }

    public Articulo buscarArticuloPorDescripcion(String descripcion) {
        Articulo resultado = null;
        int i = 0;
        if (articulos.length > 0) {
            while (articulos[i].getDescripcion() != descripcion && i < articulos.length) {
                i++;
            }
            if (articulos[i].getDescripcion().equalsIgnoreCase(descripcion)) {
                resultado = articulos[i];
            }
        }
        return resultado;
    }

    public Cliente buscarClientePorDni(String dni) {
            Cliente resultado = null;
            int i = 0;
        if (clientes.length > 0) {
            while (!clientes[i].getDni().equalsIgnoreCase(dni) && i < clientes.length) {
                i++;
            }
            if (clientes[i].getDni().equalsIgnoreCase(dni)) {
                resultado = clientes[i];
            }
        }
        return resultado;
    }

    public void mostrarArticulosPorTipoYEstado(TipoArticulo tipo, Estado estado){
            for (Articulo articulo : this.articulos) {
                if (articulo.getEstado() == estado && articulo.getTipo() == tipo) {
                    System.out.println(articulo);
                }
            }

    }

    public void mostrarArticulosPorTipo(TipoArticulo tipo) {
        for (Articulo articulo : this.articulos){
            if (articulo.getTipo() == tipo){
                System.out.println(articulo);
            }
        }
    }

    public void mostrarArticulosPorEstado(Estado estado){
        for (Articulo articulo : this.articulos){
            if (articulo.getEstado() == estado){
                System.out.println(articulo);
            }
        }
    }

    public void mostrarTodosLosArticulos() {
        System.out.println(Arrays.toString(this.articulos));
    }

    public void mostrarTodosLosClientes(){
        System.out.println(Arrays.toString(this.clientes));
    }

    public void mostrarTodasLoaVentas(){
        System.out.println(Arrays.toString(this.ventas));
    }

    public double ganancias() {
        return ingresos() - gastos();
    }

    public double ingresos(){
        double ingresos = 0;
        for (Venta venta : this.ventas){
            ingresos += venta.getTotal();
        }
        return ingresos;
    }

    public double gastos() {
        double gastos = 0;
        for (Articulo articulo : this.articulos){
            gastos += articulo.precioCompra;
        }
        return gastos;
    }
}
