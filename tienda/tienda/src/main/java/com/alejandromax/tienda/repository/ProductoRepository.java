package com.alejandromax.tienda.repository;

import com.alejandromax.tienda.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByStockLessThan(Integer limite);

    List<Producto> findByEstadoTrue();
}