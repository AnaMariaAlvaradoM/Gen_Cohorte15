package mj5_interfaces;

public class NubeAndina {
    public static void main(String[] args) {
        Empleado[] nomina = {
                new EmpleadoPlanta("Valentina Ríos", "1020304050", 4_500_000),
                new AprendizSena("Kevin Morales", "1001234567")
        };

        Tesoreria tesoreria = new Tesoreria();
        long total = tesoreria.pagar(nomina);
        System.out.println("Total nómina: $" + total);
    }
}