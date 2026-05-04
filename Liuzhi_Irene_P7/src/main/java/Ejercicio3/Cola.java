package Ejercicio3;

import Ejercicio2.Lista;

public class Cola extends Lista {

    public Cola() {
        super();
    }

    void encolar(Integer elemento){
        super.insertarFinal(elemento);
    }

    Integer desencolar(){
        Integer primero = this.primero();
        this.eliminarElemento(0);
        return primero;
    }

    Integer primero(){
        return super.getElemento(0);
    }

}
