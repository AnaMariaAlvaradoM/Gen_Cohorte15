package mj6_Colecciones;


public class PruebaTienda {
    public static void main(String[] args) {
        Pedido laura = new Pedido("Laura");
        laura.agregar("Leche");
        laura.agregar("Leche");
        laura.agregar("Pan tajado");
        laura.agregar("Huevos x6");
        System.out.println("Productos: " + laura.cantidad());
        System.out.println("Primero: " + laura.productoEn(0));
        System.out.println("¿Lleva huevos? " + laura.contiene("Huevos x6"));

        laura.cambiar(2, "Arroz 1 kg");
        laura.quitar("Leche");
        laura.imprimir();

        Tienda donJorge = new Tienda();
        System.out.println(donJorge.registrarCliente(laura.getCliente()));
        System.out.println(donJorge.registrarCliente("Andrés"));
        System.out.println(donJorge.registrarCliente("Laura"));
        System.out.println("Clientes distintos hoy: " + donJorge.cantidadClientes() + " " + donJorge.getClientesDelDia());
    }
}
