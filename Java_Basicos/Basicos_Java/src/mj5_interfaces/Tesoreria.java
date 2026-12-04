package mj5_interfaces;

public class Tesoreria {

    public long pagar(Empleado[] empleados) {
        long total = 0;
        for (int i = 0; i < empleados.length; i++) {
            System.out.println(empleados[i].desprendible());
            total = total + empleados[i].calcularPago();
        }
        return total;
    }
}
