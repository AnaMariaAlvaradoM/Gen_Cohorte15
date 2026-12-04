package mj6_Colecciones;

import java.util.LinkedHashSet;
import java.util.Set;

public class Tienda {
    private final Set<String> clientesDelDia = new LinkedHashSet<>();
    public boolean registrarCliente(String cliente) {
        return clientesDelDia.add(cliente);
    }

    public int cantidadClientes() {
        return clientesDelDia.size();
    }

    public Set<String> getClientesDelDia() {
        return new LinkedHashSet<>(clientesDelDia);
    }
}