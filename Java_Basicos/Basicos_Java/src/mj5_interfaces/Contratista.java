package mj5_interfaces;

public class Contratista extends Empleado implements Pagable, Prueba  {

    private String nombre;
    private String cedula;
    private int horas;
    private long valorHora;

    public Contratista(String nombre, String cedula, int horas, long valorHora) {
        super();
        if (nombre == null || nombre.isBlank() || cedula == null || cedula.isBlank()) {
            throw new IllegalArgumentException("El contratista necesita nombre y cédula.");
        }
        if (horas <= 0 || valorHora <= 0) {
            throw new IllegalArgumentException("Las horas y el valor de la hora deben ser mayores que 0.");
        }
        this.nombre = nombre;
        this.cedula = cedula;
        this.horas = horas;
        this.valorHora = valorHora;
    }

    @Override
    public String getBeneficiario() {
        return nombre + " (CC " + cedula + ")";
    }

    @Override
    public long calcularPago() {
        return horas * valorHora;
    }

    @Override
    public String tipoVinculacion() {
        return "";
    }
}