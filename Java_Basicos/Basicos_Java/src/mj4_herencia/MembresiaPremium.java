package mj4_herencia;

public class MembresiaPremium extends Membresia {

    public static final long CLASES_DIRIGIDAS = 40_000;

    public MembresiaPremium(String socio) {
        super(socio);
    }

    @Override
    public long calcularPrecio() {
        return super.calcularPrecio() + CLASES_DIRIGIDAS;
    }

    @Override
    public String nombrePlan() {
        return "Premium";
    }
}