package Ejercicio4;

import java.time.LocalDate;

public class ObraArte extends Articulo{

    enum Arte {PINTURA, ESCULTURA, GRABADO, FOTOGRAFIA, OTRO}

    private String autor;
    private Arte tipoArte;

    public ObraArte(Arte tipoArte, String autor, String descripcion, int origen, double precioCompra,
                    LocalDate fechaCompra){
        super(descripcion, origen, precioCompra, fechaCompra, TipoArticulo.OBRA_ARTE);
        this.autor = autor;
        this.tipoArte = tipoArte;
    }

    public double extras(){
        double extra;
        if (tipoArte == Arte.PINTURA){
            extra = precioCompra;
        }else if (tipoArte == Arte.ESCULTURA){
            extra = precioCompra * 2;
        }else if (tipoArte == Arte.GRABADO){
            extra = precioCompra * 0.6;
        }else if (tipoArte == Arte.FOTOGRAFIA){
            extra = precioCompra * 0.5;
        }else {
            extra = precioCompra * 0.2;
        }

        return extra;
    }
}
