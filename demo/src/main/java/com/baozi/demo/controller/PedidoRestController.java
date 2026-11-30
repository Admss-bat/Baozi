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

import com.baozi.demo.entity.Pedido;
import com.baozi.demo.service.PedidoService;

 // ROTA EXCLUSIVA PARA INJEÇÃO JSON COM POSTMAN
@RestController
@RequestMapping("/api/pedidos")
public class PedidoRestController {

    @Autowired
    private PedidoService service;

    // CADASTRAR PEDIDO (POST http://localhost:8080/api/pedidos)  ---------------------------------------------------
    @PostMapping
    public ResponseEntity<Pedido> cadastrar(@RequestBody Pedido pedido) {
        service.salvar(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    // LISTAR PEDIDOS (GET http://localhost:8080/api/pedidos) ---------------------------------------------
    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        return ResponseEntity.ok(service.buscaTodos());
    }

    // CONSULTAR PEDIDO POR ID (GET http://localhost:8080/api/pedidos/{id}) --------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        Pedido pedido = service.buscarPorId(id);
        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pedido);
    }

    // EXCLUIR PEDIDO (DELETE http://localhost:8080/api/pedidos/{id})  -----------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        Pedido pedido = service.buscarPorId(id);
        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
    // EDITAR PEDIDO (PUT http://localhost:8080/api/pedidos/{id}) ---------------------------------------------
    @org.springframework.web.bind.annotation.PutMapping("/{id}")
    public ResponseEntity<Pedido> editar(@PathVariable Long id, @RequestBody Pedido dadosAtualizados) {
        Pedido existente = service.buscarPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        dadosAtualizados.setId(id);
        service.editar(dadosAtualizados);
        return ResponseEntity.ok(dadosAtualizados);
    }
}
