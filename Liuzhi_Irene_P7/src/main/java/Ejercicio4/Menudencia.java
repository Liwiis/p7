package Ejercicio4;

import java.time.LocalDate;

public class Menudencia extends Articulo{

    public Menudencia(String descripcion, int origen, double precioCompra,
                    LocalDate fechaCompra) {
        super(descripcion, origen, precioCompra, fechaCompra, TipoArticulo.MENUDENCIA);
    }

    public double extras(){
        double costeExtra ;
        if (origen < 1500){
            costeExtra = 200;
        }else  if (origen >= 1500 && origen < 1700){
            costeExtra = 100;
        }else if (origen >= 1700 && origen < 1900){
            costeExtra = 50;
        }else {
            costeExtra = 20;
        }

        return costeExtra;
    }
}
