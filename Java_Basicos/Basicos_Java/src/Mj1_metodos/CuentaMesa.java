package Mj1_metodos;

public class CuentaMesa {

    public static final double PROPINA_SUGERIDA = 0.10;
    private static int cuentasAbiertas = 0;

    private int mesa;
    private String mesero;
    private long subtotal;

    public CuentaMesa(int mesa, String mesero) {
        this.mesa = mesa;
        this.mesero = mesero;
        cuentasAbiertas++;
    }

    public static int getCuentasAbiertas() {
        return cuentasAbiertas;
    }

    public int getMesa() {
        return mesa;
    }

    public String getMesero() {
        return mesero;
    }

    public long getSubtotal() {
        return subtotal;
    }

    public void setMesero(String mesero) {
        if (mesero == null || mesero.isBlank()) {
            System.out.println("El mesero no puede quedar vacío.");
            return;
        }
        this.mesero = mesero;
    }

    public void agregarConsumo(String plato, long valor) {
        subtotal = subtotal + valor;
        System.out.println("Mesa " + mesa + " · " + plato + ": $" + valor);
    }

    public long calcularPropina() {
        return calcularPropina(PROPINA_SUGERIDA);
    }

    public long calcularPropina(double porcentaje) {
        return Math.round(subtotal * porcentaje);
    }

    public long calcularTotal() {
        return subtotal + calcularPropina();
    }

    public void imprimirCuenta() {
        if (subtotal == 0) {
            System.out.println("Mesa " + mesa + ": sin consumos.");
            return;
        }
        System.out.println("Mesa " + mesa + " · atiende " + mesero);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Propina sugerida (10%): $" + calcularPropina());
        System.out.println("Total: $" + calcularTotal());
    }
}