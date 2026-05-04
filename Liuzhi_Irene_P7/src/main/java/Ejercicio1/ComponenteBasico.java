package Ejercicio1;

public class ComponenteBasico extends Componente{

    private double precio;

    public ComponenteBasico(String nombre, double precio) {
        super(nombre);
        this.precio = precio;
    }

    public double precio(){
        return precio;
    }
}
