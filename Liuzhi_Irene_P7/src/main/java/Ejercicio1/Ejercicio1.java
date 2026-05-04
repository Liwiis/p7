package Ejercicio1;

public class Ejercicio1 {
    public static void main(String[] args) {
        ComponenteBasico componente1 = new ComponenteBasico("c1", 3);
        ComponenteBasico componente2 = new ComponenteBasico("c2", 3);
        ComponenteBasico componente3 = new ComponenteBasico("c3", 3);
        ComponenteBasico componente4 = new ComponenteBasico("c4", 3);

        ComponenteCompuesto componente5 = new ComponenteCompuesto("c5");
        componente5.incluirComponente(componente1);
        componente5.incluirComponente(componente2);
        componente5.incluirComponente(componente3);
        componente5.incluirComponente(componente4);

        System.out.println(componente1 + " precio: " + componente1.precio());

        System.out.println(componente5 + " precio: " + componente5.precio());


    }
}
