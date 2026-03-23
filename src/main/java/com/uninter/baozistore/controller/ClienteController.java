package com.uninter.baozistore.controller;

import com.uninter.baozistore.model.Cliente;
import com.uninter.baozistore.repository.ClienteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clientes") // URL base: localhost:8080/clientes
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    @PostMapping // Criar [cite: 86]
    public Cliente criar(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    @GetMapping // Listar todos [cite: 88]
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}") // Buscar por ID [cite: 87]
    public Cliente buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}") // Deletar [cite: 89]
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}