package mj6_Colecciones;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final String cliente;
    private final List<String> productos = new ArrayList<>();

    public Pedido(String cliente) {
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public int cantidad() {
        return productos.size();
    }

    public String productoEn(int posicion) {
        return productos.get(posicion);
    }
    public void agregar(String producto) {
        productos.add(producto);
    }

    public boolean contiene(String producto) {
        return productos.contains(producto);
    }

    public void cambiar(int posicion, String producto) {
        productos.set(posicion, producto);
    }

    public void quitar(String producto) {
        productos.remove(producto);
    }

    public void quitarTodos(String producto) {
        productos.removeIf(p -> producto.equals(p));
    }

    public List<String> getProductos() {
        return List.copyOf(productos);
    }

    public void imprimir() {
        System.out.println("Pedido de " + cliente + " (" + cantidad() + " productos)");
        for (String producto : productos) {
            System.out.println("- " + producto);
        }
    }
}