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

import com.baozi.demo.entity.Produto;
import com.baozi.demo.service.ProdutoService;

// ROTA EXCLUSIVA PARA INJEÇÃO JSON COM POSTMAN-----------------------------------------------------

@RestController
@RequestMapping("/api/produtos")
public class ProdutoRestController {

    @Autowired
    private ProdutoService service;

    // CADASTRAR PRODUTO (POST http://localhost:8080/api/produtos)-----------------------------------------------------
    
    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody Produto produto) {
        service.salvar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    // LISTAR TODOS OS PRODUTOS (GET http://localhost:8080/api/produtos)-----------------------------------------------------
    
    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        return ResponseEntity.ok(service.buscaTodos());
    }

    // CONSULTAR PRODUTO POR ID (GET http://localhost:8080/api/produtos/{id})-----------------------------------------------------
    
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Produto produto = service.buscarPorId(id);
        if (produto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(produto);
    }

    // EXCLUIR PRODUTO (DELETE http://localhost:8080/api/produtos/{id})-----------------------------------------------------
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Produto produto = service.buscarPorId(id);
        if (produto == null) {
            return ResponseEntity.notFound().build();
        }
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
    
    // EDITA PRODUTO (PUT http://localhost:8080/api/produtos/{id})  -----------------------------------------------------
    
    @org.springframework.web.bind.annotation.PutMapping("/{id}")
    public ResponseEntity<Produto> editar(@PathVariable Long id, @RequestBody Produto dadosAtualizados) {
        Produto existente = service.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        dadosAtualizados.setId(id);
        service.editar(dadosAtualizados);
        return ResponseEntity.ok(dadosAtualizados);
    }
}
