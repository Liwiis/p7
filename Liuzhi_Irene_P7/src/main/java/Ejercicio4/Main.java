package Ejercicio4;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

import static Ejercicio4.TipoArticulo.MENUDENCIA;
import static Ejercicio4.TipoArticulo.VOLUMINOSO;

public class Main {
    public static Scanner scTexto = new Scanner(System.in);
    public static Scanner scNumeros = new Scanner(System.in);

    public static void menu() {
        System.out.println("***************          MENÚ          ***************");
        System.out.println("1. Registrar nuevo artículo");
        System.out.println("2. Registrar nuevo cliente");
        System.out.println("3. Gestionar cambios de contrato");
        System.out.println("4. Registrar venta");
        System.out.println("5. Gastos, ingresos y ganancias");
        System.out.println("6. Buscador");
        System.out.println("7. Salir");
        System.out.println("Elige una opción del menú: ");
    }

    public static void registrarNuevoCliente(Tienda tienda) {
        System.out.println("*************** REGISTRO DE CLIENTES ***************");
        System.out.println("Nombre y apellidos: ");
        String nombre = scTexto.next();
        System.out.println("DNI: ");
        String dni = scTexto.next();
        System.out.println("Teléfono: ");
        String telefono = scTexto.next();
        System.out.println("Correo electrónico: ");
        String email = scTexto.next();
        System.out.println("Dirección: ");
        String direccion = scTexto.next();

        System.out.println("Tipo de contrato del cliente (ESTANDAR/PREFERENTE/SIN_CONTRATO): ");
        String tipoContrato = scTexto.next();

        Cliente cliente = new Cliente(dni, nombre, telefono, email, direccion,
                Cliente.Contrato.valueOf(tipoContrato.toUpperCase()));

        boolean posible = tienda.registrarCliente(cliente);
        if (posible) {
            System.out.println("--------------------- Registrado correctamente ----------------\n"
                    + cliente + "\n----------------------------------------------------------------\n");
            tienda.mostrarTodosLosClientes();
        } else {
            System.out.println("-*-*-*-*-*- No ha sido posible registrar el cliente -*-*-*-*-*-");
        }
    }

    public static void registrarNuevoArticulo(Tienda tienda) {
        System.out.println("*************** REGISTRO DE ARTÍCULOS ***************");
        System.out.println("Descripción: ");
        String descripcion = scTexto.next();
        System.out.println("Año de origen: ");
        int anyoOrigen = scNumeros.nextInt();
        System.out.println("Precio de compra: ");
        double precioCompra = scNumeros.nextDouble();
        System.out.println("Fecha de compra (dd/mm/aaaa): ");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaCompra = LocalDate.parse(scNumeros.next(), formato);

        System.out.println("Tipo de artículo (MENUDENCIA/OBRA_ARTE/VOLUMINOSO): ");
        String tipoArticulo = scTexto.next();
        TipoArticulo tipo = TipoArticulo.valueOf(tipoArticulo.toUpperCase());

        Articulo articulo;
        switch (tipo) {
            case MENUDENCIA -> {
                articulo = new Menudencia(descripcion, anyoOrigen, precioCompra, fechaCompra);

            }
            case TipoArticulo.OBRA_ARTE -> {
                System.out.println("Autor/a: ");
                String autor = scTexto.next();

                System.out.println("Tipo de obra de arte (PINTURA/ESCULTURA/GRABADO/FOTOGRAFIA/OTRO): ");
                String tipoArte = scTexto.next();
                ObraArte.Arte tipo2 = ObraArte.Arte.valueOf(tipoArte.toUpperCase());
                articulo = new ObraArte(tipo2, autor, descripcion, anyoOrigen, precioCompra, fechaCompra);

            }
            default -> {
                System.out.println("Peso: ");
                double peso = scNumeros.nextDouble();
                System.out.println("¿El objetivo tiene dimensiones?(SI/NO): ");
                String respuesta = scTexto.next();

                //Pedir si sí o si no (do-while)
                //Si ha dicho que si tal (if-else)
                //else lo otro

                while (!respuesta.equalsIgnoreCase("no") && !respuesta.equalsIgnoreCase("si")) {
                    System.out.println("Dato introducido incorrecto");
                    respuesta = scTexto.next();
                }

                if (respuesta.equalsIgnoreCase("si")) {
                    System.out.println("Introduce el alto: ");
                    double alto = scNumeros.nextDouble();

                    System.out.println("Introduce el ancho: ");
                    double ancho = scNumeros.nextDouble();

                    System.out.println("Introduce el largo: ");
                    double largo = scNumeros.nextDouble();

                    articulo = new Voluminoso(descripcion, anyoOrigen, precioCompra, fechaCompra,
                            peso, alto, largo, ancho);
                } else {
                    articulo = new Voluminoso(descripcion, anyoOrigen, precioCompra, fechaCompra,
                            peso);
                }
            }
        }

        boolean posible = tienda.registrarArticulo(articulo);
        if (posible) {
            System.out.println("--------------------- Registrado correctamente ----------------\n"
                    + articulo + "\n----------------------------------------------------------------\n");
        } else {
            System.out.println("-*-*-*-*-*- No ha sido posible registrar el artículo -*-*-*-*-*-");
        }
    }

    public static void cambiarContrato(Tienda tienda) {
        Scanner sc = new Scanner(System.in);
        System.out.println("DNI del cliente: ");
        String dni = sc.next();
        Cliente cliente = tienda.buscarClientePorDni(dni);
        if (cliente == null) {
            System.out.println("-*-*-*-*-*-*-*-*-*-* El cliente no existe -*-*-*-*-*-*-*-*-*-*-");
        } else {
            System.out.println("Tipo del nuevo contrato (ESTANDAR/PREFERENTE/SIN_CONTRATO):");
            String contrato = sc.next();
            cliente.setContrato(Cliente.Contrato.valueOf(contrato.toUpperCase()));
            System.out.println("-------------------- Cambio de contrato realizado --------------\n" +
                    cliente + "----------------------------------------------------------------");

            tienda.mostrarTodosLosClientes();
        }
    }

    public static void registrarVenta(Tienda tienda){
        Scanner sc = new Scanner(System.in);
        System.out.println("Rellene los datos de la venta:");
        System.out.println("DNI del cliente: ");
        String dni = sc.next();
        Cliente cliente = tienda.buscarClientePorDni(dni);
        Venta venta = new Venta(cliente);
        System.out.println("¿Cuántos artículos incluye la venta?:");
        int numArticulos = sc.nextInt();
        for (int i = 0; i < numArticulos; i++){
            System.out.println("ID del artículo: ");
            int id= sc.nextInt();
            Articulo articulo = tienda.buscarArticuloPorId(id);
            venta.incluirArticulo(articulo);
        }
        tienda.registrarVenta(venta);
        System.out.println("------------------ Venta realizada y registrada --------------");
        System.out.println(venta);
    }


    public static void main(String[] args) {
        Tienda paquita = new Tienda();
        System.out.println("*************** TIENDA DE ANTIGüEDADES ***************");
        menu();
        int opcion = scTexto.nextInt();
        do {
            switch (opcion) {
                case 1 -> registrarNuevoArticulo(paquita);
                case 2 -> registrarNuevoCliente(paquita);
                case 3 -> cambiarContrato(paquita);
                case 4 -> registrarVenta(paquita);
                case 5-> {
                    paquita.mostrarTodosLosArticulos();
                    System.out.println(paquita.buscarArticuloPorId(1));
                    System.out.println(paquita.buscarArticuloPorId(2));
                }
            }
            System.out.println("*************** TIENDA DE ANTIGüEDADES ***************");
            menu();
            opcion = scTexto.nextInt();
        } while (opcion > 0 && opcion < 7);


    }
}
