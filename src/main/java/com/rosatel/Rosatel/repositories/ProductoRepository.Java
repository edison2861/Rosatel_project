package com.rosatel.Rosatel.repositories;

import com.rosatel.Rosatel.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByCategoriaNombreIgnoreCase(String nombreCategoria);
}