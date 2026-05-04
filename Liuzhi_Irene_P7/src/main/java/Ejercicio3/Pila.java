package Ejercicio3;

import Ejercicio2.Lista;

public class Pila extends Lista {

    public Pila() {
        super();
    }

    void apilar(Integer elemento){
        super.insertarPrincipio(elemento);
    }

    Integer cima() {
        return super.getElemento(0);
    }

    Integer desapilar() {
        Integer cima = cima();
        super.eliminarElemento(0);
        return cima;
    }


}
