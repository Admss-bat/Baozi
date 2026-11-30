package com.baozi.demo.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozi.demo.service.ClienteService;
import com.baozi.demo.service.PedidoService;
import com.baozi.demo.service.ProdutoService;

// ROTA EXCLUSIVA PARA POSTMAN

@RestController
@RequestMapping("/api")
public class ListaRestController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private PedidoService pedidoService;

    
    // LISTA EM JSON TODOS OS CLIENTES, PRODDUTOS E PEDIDOS
    @GetMapping("/listar-tudo")
    public Map<String, Object> listarTudo() {
        Map<String, Object> resultado = new LinkedHashMap<>();
        resultado.put("clientes", clienteService.buscaTodos());
        resultado.put("produtos", produtoService.buscaTodos());
        resultado.put("pedidos", pedidoService.buscaTodos());

        return resultado;
    }
}