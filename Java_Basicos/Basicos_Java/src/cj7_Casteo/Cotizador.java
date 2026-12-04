package cj7_Casteo;

public class Cotizador {
    public static void main(String[] args) {
        final int TARIFA_POR_KILO = 4200;
        String campoPeso = "2.014";
        String campoCajas = "3";

        double pesoKg = Double.parseDouble(campoPeso);
        int cajas = Integer.parseInt(campoCajas);

        double costo = pesoKg * TARIFA_POR_KILO;
        System.out.println("Costo calculado: " + costo);

        int gramos = (int) Math.round(pesoKg * 1000);
        System.out.println("Peso en la guía: " + gramos + " g en " + cajas + " cajas");

        long costoCobrado = Math.round(costo);
        System.out.println("Costo a cobrar: $" + costoCobrado);
    }
}
