package co.taquilla.taquilla_api.model;

public class Evento {

    private static final int CARGO_SERVICIO_PORCENTAJE = 10;

    private final Long id;
    private final String nombre;
    private final int precio;
    private final int aforo;
    private int vendidas;

    public Evento(Long id, String nombre, int precio, int aforo, int vendidas) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.aforo = aforo;
        this.vendidas = vendidas;
    }

    public int cuposDisponibles() {
        return aforo - vendidas;
    }

    public int calcularTotal(int cantidad) {
        int subtotal = precio * cantidad;
        int cargo = subtotal * CARGO_SERVICIO_PORCENTAJE / 100;
        return subtotal + cargo;
    }

    public void registrarVenta(int cantidad) {
        vendidas = vendidas + cantidad;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVendidas() {
        return vendidas;
    }
}
