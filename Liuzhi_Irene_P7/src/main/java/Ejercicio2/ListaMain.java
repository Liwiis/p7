package Ejercicio2;

public class ListaMain {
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


        lista2.insertarMedio(10, 2);
        System.out.println(lista2);
        Lista lista3 = new Lista();
        lista3.insertarLista(lista2);
        System.out.println(lista3);
        Lista lista4 = Lista.concatenar(lista3, lista1);
        System.out.println(lista4);
        System.out.println(lista2.iguales(lista3));

        System.out.println(lista4.buscar(null));
        lista4.eliminarElemento(6);
        System.out.println(lista4);

        System.out.println(lista1.getElemento(0));
        Lista lista5 = new Lista();
        System.out.println(lista5.vacia());


    }
}
