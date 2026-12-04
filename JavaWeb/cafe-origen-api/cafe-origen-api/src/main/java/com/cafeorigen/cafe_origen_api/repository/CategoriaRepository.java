package com.cafeorigen.cafe_origen_api.repository;

import com.cafeorigen.cafe_origen_api.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}