//package com.cafeorigen.cafe_origen_api.repository;
//
//import com.cafeorigen.cafe_origen_api.model.Producto;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class ProductoRepositoryEnMemoria implements ProductoRepository {
//
//    private final List<Producto> productos = new ArrayList<>();
//    private Long siguienteId = 5L;
//
//    public ProductoRepositoryEnMemoria() {
//        productos.add(new Producto(1L, "Tinto campesino", "Café filtrado en olla, suave y dulce.", 3500));
//        productos.add(new Producto(2L, "Capuchino de la casa", "Espresso de Huila con leche texturizada.", 8500));
//        productos.add(new Producto(3L, "Filtrado de Nariño", "Método V60, notas a panela y naranja.", 9000));
//        productos.add(new Producto(4L, "Pandebono recién horneado", "Sale del horno cada hora.", 4000));
//    }
//
//    @Override
//    public List<Producto> buscarTodos() {
//        return productos;
//    }
//
//    @Override
//    public Optional<Producto> buscarPorId(Long id) {
//        for (Producto producto : productos) {
//            if (producto.getId().equals(id)) {
//                return Optional.of(producto);
//            }
//        }
//        return Optional.empty();
//    }
//
//    @Override
//    public Producto guardar(Producto producto) {
//        if (producto.getId() == null) {
//            producto.setId(siguienteId);
//            siguienteId++;
//            productos.add(producto);
//        }
//        return producto;
//    }
//}