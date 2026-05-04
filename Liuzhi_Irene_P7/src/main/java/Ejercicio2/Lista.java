package Ejercicio2;

import java.util.Arrays;

public class Lista {
    Integer[] lista;

    public Lista(){
        lista = new Integer[0];
    }

    public int getLength(){
        return lista.length;
    }

    public boolean vacia(){
        return getLength() == 0;
    }

    public void insertarFinal(Integer num){
        lista = Arrays.copyOf(lista, lista.length + 1);
        lista [lista.length - 1] = num;
    }
    public void insertarPrincipio(Integer num){
        lista = Arrays.copyOf(lista, lista.length + 1);
        System.arraycopy(lista, 0, lista, 1, lista.length - 1);
        lista[0] = num;
    }

    public void insertarMedio (Integer num, int indice){
        lista = Arrays.copyOf(lista, lista.length + 1);
        System.arraycopy(lista, indice, lista, indice + 1, lista.length - 1 - indice);
        lista[indice] = num;
    }

    public void insertarLista(Lista nuevaLista){
        for (int i = 0; i < nuevaLista.lista.length; i++) {
            this.insertarFinal(nuevaLista.lista[i]);
        }
    }

    public Integer eliminarElemento(int indice) {
        Integer valor = indice < lista.length ? lista[indice]:null;
        if (indice < lista.length) {
            System.arraycopy(lista, indice + 1, lista, indice, lista.length - 1 - indice);
            lista = Arrays.copyOf(lista, lista.length - 1);
        }
        return valor;
    }

    public Integer getElemento(int indice) {
        Integer valor = indice < lista.length ? lista[indice]:null;
        return valor;
    }

    public int buscar(Integer valor) {
        int i = 0;
        while (i < lista.length && valor != lista[i]) {
            i++;
        }
        if (i > lista.length) {
            i = -1;
        }
        return i;
    }

    public boolean iguales(Lista lista1){
        boolean iguales = lista1.lista.length == this.lista.length;
        int i = 0;
        while (iguales && i < lista1.lista.length) {
            iguales = lista1.lista[i] == this.lista[i];
            i++;
        }
        return iguales;
    }

    @Override
    public String toString() {
        return Arrays.toString(lista);
    }

    public static Lista concatenar(Lista lista1, Lista lista2){
        Lista lista3 = new Lista();
        lista3.insertarLista(lista1);
        lista3.insertarLista(lista2);
        return lista3;
    }
}
