package com.rosatel.Rosatel.controllers;

import com.rosatel.Rosatel.models.ProductoModel;
import com.rosatel.Rosatel.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public List<ProductoModel> listarTodos() {
        return productoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoModel> obtenerPorId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProductoModel crear(@RequestBody ProductoModel producto) {
        return productoRepository.save(producto);
    }


    @GetMapping("/categoria/{cat}")
    public List<ProductoModel> listarPorCategoria(@PathVariable String cat) {
        return productoRepository.findByCategoriaIgnoreCase(cat);
    }

    @GetMapping("/buscar")
    public List<ProductoModel> buscarPorNombre(@RequestParam String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

        @GetMapping("/presupuesto/{precio}")
    public List<ProductoModel> filtrarPorPrecio(@PathVariable Integer precio) {
        return productoRepository.findByPrecioLessThanEqual(precio);
    }
}