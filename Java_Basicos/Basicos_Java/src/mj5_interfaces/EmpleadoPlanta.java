package mj5_interfaces;

public class EmpleadoPlanta extends Empleado {

    public static final long APORTE_SALUD = 4;
    public static final long APORTE_PENSION = 4;

    private long salario;

    public EmpleadoPlanta(String nombre, String cedula, long salario) {
        super(nombre, cedula);
        if (salario < SALARIO_MINIMO) {
            throw new IllegalArgumentException("El salario no puede ser menor al mínimo. Llegó: " + salario);
        }
        this.salario = salario;
    }

    @Override
    public long calcularPago() {
        long descuentoSalud = salario * APORTE_SALUD / 100;
        long descuentoPension = salario * APORTE_PENSION / 100;
        return salario - descuentoSalud - descuentoPension;
    }

    @Override
    public String tipoVinculacion() {
        return "Planta";
    }
}