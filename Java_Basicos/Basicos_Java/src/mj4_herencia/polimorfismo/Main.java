package mj4_herencia.polimorfismo;

public class Main {
    public static void main(String[] args) {

        MetodoPago papitas1 = new PagoPSE();
        papitas1.procesar();

        MetodoPago pago = new PagoNequi();
        pago.procesar();

        MetodoPago papitas = new PagoPSE();
        papitas.procesar();
    }
}
