package com.cafeorigen.cafe_origen_api.dto;

import com.cafeorigen.cafe_origen_api.model.Categoria;
import com.cafeorigen.cafe_origen_api.model.Producto;

import java.util.ArrayList;
import java.util.List;

public record CategoriaResponse(Long id, String nombre, List<String> productos) {

    public static CategoriaResponse desde(Categoria categoria) {
        List<String> nombres = new ArrayList<>();
        for (Producto producto : categoria.getProductos()) {
            nombres.add(producto.getNombre());
        }
        return new CategoriaResponse(categoria.getId(), categoria.getNombre(), nombres);
    }
}