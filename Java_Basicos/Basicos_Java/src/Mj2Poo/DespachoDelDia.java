package Mj2Poo;

public class DespachoDelDia {
    public static void main(String[] args) {

        //! OBJETO 1
        Envio envio1 = new Envio();
        Envio envio2 = new Envio("Pepito", 12.5, 'A', true);
        System.out.println("---Info Envio 1:");
        System.out.println(envio1.getCliente());
        System.out.println(envio2.getCliente());








    }
}
