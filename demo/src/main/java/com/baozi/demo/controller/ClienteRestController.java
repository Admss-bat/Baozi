package com.baozi.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozi.demo.entity.Cliente;
import com.baozi.demo.service.ClienteService;

 //ROTA EXCLUSIVA PARA INJEÇÃO COM POSTMAN
@RestController
@RequestMapping("/api/clientes")
public class ClienteRestController {

    @Autowired
    private ClienteService service;

    // CADASTRAR CLIENTE (POST http://localhost:8080/api/clientes) ----------------------------------------------------------------
    @PostMapping
    public ResponseEntity<Cliente> cadastrar(@RequestBody Cliente cliente) {
        service.salvar(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    // LISTAR TODOS OS CLIENTES (GET http://localhost:8080/api/clientes) ----------------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<Cliente>> listarTodos() {
        return ResponseEntity.ok(service.buscaTodos());
    }

    // CONSULTAR CLIENTE POR ID (GET http://localhost:8080/api/clientes/{id}) ----------------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        Cliente cliente = service.buscarPorId(id);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cliente);
    }

    // EXCLUIR CLIENTE (DELETE http://localhost:8080/api/clientes/{id}) ----------------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Cliente cliente = service.buscarPorId(id);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
    // EDITAR CLIENTE (PUT http://localhost:8080/api/clientes/{id}) ----------------------------------------------------------------
    @org.springframework.web.bind.annotation.PutMapping("/{id}")
    public ResponseEntity<Cliente> editar(@PathVariable Long id, @RequestBody Cliente dadosAtualizados) {
        Cliente existente = service.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        dadosAtualizados.setId(id);
        service.editar(dadosAtualizados);
        return ResponseEntity.ok(dadosAtualizados);
    }
}
