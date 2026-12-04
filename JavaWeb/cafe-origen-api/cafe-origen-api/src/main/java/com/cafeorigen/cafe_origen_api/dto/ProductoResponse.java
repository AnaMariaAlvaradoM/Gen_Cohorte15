package com.cafeorigen.cafe_origen_api.dto;

import com.cafeorigen.cafe_origen_api.model.Producto;

public record ProductoResponse(Long id, String nombre, String descripcion, int precio, String categoria) {

    public static ProductoResponse desde(Producto producto) {
        String categoria = null;
        if (producto.getCategoria() != null) {
            categoria = producto.getCategoria().getNombre();
        }
        return new ProductoResponse(producto.getId(), producto.getNombre(),
                producto.getDescripcion(), producto.getPrecio(), categoria);
    }
}