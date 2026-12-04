package com.cafeorigen.cafe_origen_api.controller;

import com.cafeorigen.cafe_origen_api.dto.CategoriaResponse;
import com.cafeorigen.cafe_origen_api.model.Categoria;
import com.cafeorigen.cafe_origen_api.repository.CategoriaRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public List<CategoriaResponse> listar() {
        List<CategoriaResponse> respuesta = new ArrayList<>();
        for (Categoria categoria : categoriaRepository.findAll()) {
            respuesta.add(CategoriaResponse.desde(categoria));
        }
        return respuesta;
    }
}