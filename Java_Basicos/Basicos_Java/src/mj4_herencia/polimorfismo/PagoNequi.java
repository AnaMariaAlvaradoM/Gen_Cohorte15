package mj4_herencia.polimorfismo;

public class PagoNequi extends MetodoPago{

    @Override
    public void procesar() {
        System.out.println("Pagando con Nequi");
    }
}
