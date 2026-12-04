package mj5_interfaces.ejemploCarro;

public abstract class Vehiculo{

    protected String marca;

    // método concreto — todas las hijas lo heredan
    public void encender() {
        System.out.println("Prendiendo");
    }

    // método abstracto — cada hija lo implementa
    //No tienen implemenctación
    public abstract double calcularCostoKm();
}
