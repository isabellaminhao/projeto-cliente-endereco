package com.senai.apicadastroclienteendereco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apicadastroclienteendereco.entities.Cliente;
import com.senai.apicadastroclienteendereco.repositories.ClienteRepository;

@Service
public class ClienteService {
	
	@Autowired
	private ClienteRepository repository;
	
	public Cliente salvarCliente(Cliente cliente) {
		return repository.save(cliente);
	}
	
	public List<Cliente> listarClientes(){
		return repository.findAll();
	}
	
	public Cliente buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	public void deletarCliente(Long id) {
		repository.deleteById(id);
	}
	
	

}
