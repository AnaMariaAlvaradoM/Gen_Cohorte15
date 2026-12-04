package mj4_herencia.polimorfismo;

public class PagoPSE extends MetodoPago{

    @Override
    public void procesar(){
        System.out.println("pagando desde PSE");
    }
}
