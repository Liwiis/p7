package Ejercicio1;

import java.util.Arrays;

public class ComponenteCompuesto extends Componente{

    private Componente[] componentes;

    public ComponenteCompuesto(String nombre){
        super(nombre);
        componentes = new Componente[0];
    }

    public void incluirComponente(Componente componente){
        componentes = Arrays.copyOf(componentes, componentes.length + 1);
        componentes[componentes.length - 1] = componente;
    }

    public double precio(){
        double total = 0;
        for (int i = 0; i <= componentes.length - 1; i++){
            total += componentes[i].precio();
        }
        return total;
    }

    @Override
    public String toString (){
        return super.toString() + Arrays.toString(componentes);
    }

}
