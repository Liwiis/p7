package Ejercicio3;

import Ejercicio2.Lista;

public class Ejercicio3Main {
    public static void main(String[] args) {
        Lista lista1 = new Lista();
        lista1.insertarPrincipio(1);
        lista1.insertarPrincipio(2);
        lista1.insertarPrincipio(3);
        lista1.insertarPrincipio(4);
        lista1.insertarPrincipio(null);
        Lista lista2 = new Lista();
        lista2.insertarFinal(1);
        lista2.insertarFinal(2);
        lista2.insertarFinal(3);
        lista2.insertarFinal(4);
        lista2.insertarFinal(null);
        System.out.println(lista1);

        Pila pila = new Pila();
        Cola cola = new Cola();

        pila.insertarLista(lista1);
        cola.insertarLista(lista2);
    }
}
