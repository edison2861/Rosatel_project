package com.rosatel.Rosatel.repositories;

import com.rosatel.Rosatel.models.ProductoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<ProductoModel, Long> {

List<ProductoModel> findByCategoriaIgnoreCase(String categoria);
List<ProductoModel> findByNombreContainingIgnoreCase(String nombre);
List<ProductoModel> findByPrecioLessThanEqual(Integer precio);
}