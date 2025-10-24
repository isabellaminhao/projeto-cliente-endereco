package com.senai.apicadastroclienteendereco.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table (name = "tb_cliente")
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O nome é obrigatório.")
	@Size(min = 3, max = 100, message = "O nome do cliente deve conter entre 3 e 100 caracteres")
	@Column(name = "nome_cliente")
	private String nome;
	
	@Email(message = "Email inválido.")
	@NotBlank(message = "O email é obrigatório.")
	@Size(min = 5, max = 100, message = "O email deve ter entre 5 e 100 caracteres")
	@Column(name = "email_cliente", unique = true)
	private String email;
	
	@Min(value = 18, message = "O cliente deve ter pelo menos 18 anos." )
	@Column(name = "idade_cliente")
	private int idade;
	
	@Pattern(regexp = "\\d{3}.\\d{3}.\\d{3}-\\d{2}", message = "O CPF deve seguir o padrão 000.000.000-00")
	@NotBlank(message = "O CPF é obrigatório.")
	//@Size(min = 11, max = 11, message = "O CPF deve conter 11 digitos.")
	@Column(name = "cpf_cliente", unique = true)
	private String cpf;
	
	public Cliente() {
		
	}
	
	public Cliente(String nome, String email, int idade, String cpf) {
		this.nome = nome;
		this.email = email;
		this.idade = idade;
		this.cpf = cpf;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	

	
	
}
