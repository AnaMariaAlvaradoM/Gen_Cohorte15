package mj5_interfaces;

public abstract class Empleado implements Pagable {

    public static final long SALARIO_MINIMO = 1_750_905;

    private String nombre;
    private String cedula;

    public Empleado(String nombre, String cedula) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El empleado necesita un nombre.");
        }
        if (cedula == null || cedula.isBlank()) {
            throw new IllegalArgumentException("El empleado necesita una cédula.");
        }
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public abstract long calcularPago();

    public abstract String tipoVinculacion();

    public String desprendible() {
        return tipoVinculacion() + " · " + nombre + " · CC " + cedula + " · $" + calcularPago();
    }
}