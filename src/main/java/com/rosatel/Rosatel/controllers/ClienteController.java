package com.rosatel.Rosatel.controllers;

import com.rosatel.Rosatel.models.ClienteModel;
import com.rosatel.Rosatel.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public List<ClienteModel> listarClientes() {
        return clienteRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteModel> obtenerCliente(@PathVariable Long id) {
        return clienteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ClienteModel registrar(@RequestBody ClienteModel cliente) {
        return clienteRepository.save(cliente);
    }


    @GetMapping("/email/{correo}")
    public ResponseEntity<ClienteModel> buscarPorEmail(@PathVariable String correo) {
        return clienteRepository.findByEmail(correo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/total")
    public Long contarClientes() {
        return clienteRepository.count();
    }
}