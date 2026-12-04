package com.cafeorigen.cafe_origen_api.service;

import com.cafeorigen.cafe_origen_api.dto.ProductoRequest;
import com.cafeorigen.cafe_origen_api.model.Categoria;
import com.cafeorigen.cafe_origen_api.model.Producto;
import com.cafeorigen.cafe_origen_api.repository.CategoriaRepository;
import com.cafeorigen.cafe_origen_api.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Optional<Producto> crear(ProductoRequest request) {
        Optional<Categoria> categoria = categoriaRepository.findById(request.categoriaId());
        if (categoria.isEmpty()) {
            return Optional.empty();
        }
        Producto nuevo = request.aEntidad(categoria.get());
        return Optional.of(productoRepository.save(nuevo));
    }

    public Optional<Producto> actualizar(Long id, ProductoRequest request) {
        Optional<Producto> encontrado = productoRepository.findById(id);
        Optional<Categoria> categoria = categoriaRepository.findById(request.categoriaId());
        if (encontrado.isEmpty() || categoria.isEmpty()) {
            return Optional.empty();
        }
        Producto producto = encontrado.get();
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setCategoria(categoria.get());
        return Optional.of(productoRepository.save(producto));
    }

    public boolean eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            return false;
        }
        productoRepository.deleteById(id);
        return true;
    }
}