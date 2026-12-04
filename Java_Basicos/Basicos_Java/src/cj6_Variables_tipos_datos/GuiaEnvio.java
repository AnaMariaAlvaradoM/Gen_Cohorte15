package cj6_Variables_tipos_datos;

public class GuiaEnvio {
    public static void main(String[] args) {
        long numeroGuia = 3_104_587_221L;
        String ciudadDestino = "Tunja";
        char zona = 'B';
        String destinatario = "Valentina Ríos";
        int cajas = 3;
        double pesoKg = 2.75;
        boolean esFragil = true;
        int valorDeclarado = 350_000;

        System.out.println("============ ENVÍOS ANDINOS ============");
        System.out.printf("Guía N.º:      %d%n", numeroGuia);
        System.out.printf("Destino:       %s (zona %c)%n", ciudadDestino, zona);
        System.out.printf("Destinatario:  %s%n", destinatario.toUpperCase());
        System.out.printf("Contenido:     %d cajas, %.2f kg%n", cajas, pesoKg);
        System.out.printf("Frágil:        %b%n", esFragil);
        System.out.printf("Valor decl.:   $%,d%n", valorDeclarado);
        System.out.println("========================================");

    }
}
