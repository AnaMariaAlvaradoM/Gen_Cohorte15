package cj6_Variables_tipos_datos;

public class Pruebas {
    public static void main(String[] args) {
        int A = 3;
        int a = 5;

        System.out.println(a + A);

        System.out.println("byte:   " + Byte.MIN_VALUE + " a " + Byte.MAX_VALUE);
        System.out.println("short:  " + Short.MIN_VALUE + " a " + Short.MAX_VALUE);
        System.out.println("int:    " + Integer.MIN_VALUE + " a " + Integer.MAX_VALUE);
        System.out.println("long:   " + Long.MIN_VALUE + " a " + Long.MAX_VALUE);
        System.out.println("float:  hasta " + Float.MAX_VALUE);
        System.out.println("double: hasta " + Double.MAX_VALUE);

        System.out.print("Origen: Bogotá");
        System.out.print(" -> ");
        System.out.println("Destino: Tunja");
        System.out.println("Cajas\tPeso\tZona");
        System.out.println("3\t2.75\tB");
        System.out.println("Nota: \"manipular con cuidado\"");
    }
}
