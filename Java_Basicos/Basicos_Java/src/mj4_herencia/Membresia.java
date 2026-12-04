package mj4_herencia;

public class Membresia {

    public static final long PRECIO_BASE = 90_000;

    private String socio;

    public Membresia(String socio) {
        if (socio == null || socio.isBlank()) {
            throw new IllegalArgumentException("La membresía necesita el nombre del socio.");
        }
        this.socio = socio;
    }

    public String getSocio() {
        return socio;
    }

    public long calcularPrecio() {
        return PRECIO_BASE;
    }

    public String nombrePlan() {
        return "Básica";
    }

    @Override
    public String toString() {
        return nombrePlan() + " · " + socio + " · $" + calcularPrecio() + " al mes";
    }
}

