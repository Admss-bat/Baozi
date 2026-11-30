package com.baozi.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.baozi.demo.entity.Cliente;
import com.baozi.demo.service.ClienteService;

@Controller
@RequestMapping("/layers")
public class ClienteController {

	@Autowired
	private ClienteService service;
	
	
	// PÁGINA DE CADASTO DE CLIENTE ------------------------------------------------------------------------------
	
	@GetMapping("/cadastrar-cliente")
	public String cadastroCliente(Cliente cliente) {
		return ("layers/cadastrar-cliente");
		
	}
	
	
	//CADASTRO DE CLIENTES ------------------------------------------------------------------------------
	
	@PostMapping("/cadastrar-cliente/salvar")
	public String salvarCliente(Cliente cliente) {
		
		service.salvar(cliente);
		return "redirect:/layers/listar-clientes"; 
		
	}
	
	//LISTAR CLIENTES CADASTRADOS ---------------------------------------------------------------------
	
	@GetMapping("/listar-clientes")
	public String listaCliente(ModelMap model) {
		
		model.addAttribute("cliente", service.buscaTodos());
		return ("layers/listar-cliente");

	}
	
	
	@PostMapping("/cadastrar-cliente/editar")
	public String editar(Cliente cliente) {
		
		service.editar(cliente);
		return ("redirect:/layers/listar-clientes"); 
		
	}
	
	// DELETAR CLIENTES POR ID------------------------------------------------------------------------------
	
	@GetMapping("/cliente/deletar/{id}")
	public String excluir(@PathVariable("id") Long id, ModelMap model) {
		
		service.excluir(id);
		return listaCliente(model);
		
	}
	
	// EDITAR CLIENTES POR ID------------------------------------------------------------------------------
	
	@GetMapping("/cadastrar-cliente/editar/{id}")
	public String editar(@PathVariable("id") Long id, ModelMap model) {
		
		model.addAttribute("cliente", service.buscarPorId(id));
		return ("layers/cadastrar-cliente");
	}
	
}
