package mj4_herencia;

public class MembresiaEstudiante extends Membresia {
    private String universidad;

    public MembresiaEstudiante(String socio, String universidad) {
        super(socio);
        if (universidad == null || universidad.isBlank()) {
            throw new IllegalArgumentException("La membresía de estudiante necesita la universidad.");
        }
        this.universidad = universidad;
    }

    public String getUniversidad() {
        return universidad;
    }

    @Override
    public long calcularPrecio() {
        return super.calcularPrecio() * 70 / 100;
    }

    @Override
    public String nombrePlan() {
        return "Estudiante (" + universidad + ")";
    }
}
