package Ejercicio1;

public abstract class Componente {
    protected String nombre;
    protected int id;
    protected static int ultimoId = 0;

    public Componente(String nombre) {
        this.id = ultimoId + 1;
        ultimoId = id;
        this.nombre = nombre;
    }

    @Override
    public String toString(){
        return nombre + " (id: " + id + ") ";
    }

    public abstract double precio();
}
