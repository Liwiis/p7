package Ejercicio4;

public class Cliente {
    enum Contrato {
        ESTANDAR, PREFERENTE;
    }

    private String dni;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private String direccion;
    private Contrato contrato;
    private double descuentoAcumulado;

    public Cliente(String dni, String nombreCompleto, String telefono, String correo, String direccion,
                   Contrato contrato){
        this.dni = dni;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.contrato = contrato;
        this.descuentoAcumulado = 0;
    }

    public void acumularDescuento(double precioCompra){
        if (contrato == Contrato.PREFERENTE) {
            descuentoAcumulado += precioCompra * 0.25;
        } else {
            descuentoAcumulado += precioCompra * 0.05;
        }
    }

    public void setDescuento(double descuento){
        this.descuentoAcumulado = descuento;
    }

    public double getDescuento(){
        return descuentoAcumulado;
    }

    public void setContrato(Contrato contrato){
        this.contrato = contrato;
    }

    public String getDni(){
        return dni;
    }

    public String toString() {
        return "DNI: " + this.dni + "\n" +
                "Nombre: " + this.nombreCompleto +
                "\nTeléfono: " + this.telefono +
                "\nCorreo electrónico: " + this.correo +
                "\nDirección: " + this.direccion +
                "\nTipo de contrato del cliente: " + this.contrato +
                "\nDescuento acumulado: " + this.descuentoAcumulado;
    }

    public boolean equals(Object otro) {
        Cliente otroCliente = (Cliente) otro;
        return this.dni.equals(otroCliente.dni);
    }




}
