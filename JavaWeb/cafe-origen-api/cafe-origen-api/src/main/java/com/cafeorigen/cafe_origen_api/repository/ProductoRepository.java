package com.cafeorigen.cafe_origen_api.repository;



import com.cafeorigen.cafe_origen_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}