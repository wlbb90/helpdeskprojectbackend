package com.wagner.helpdesk.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.wagner.helpdesk.domain.dtos.ClienteDTO;
import com.wagner.helpdesk.domain.enums.Perfil;

@Entity
public class Cliente extends Pessoa {


	private static final long serialVersionUID = 1L;
		
	@JsonIgnore /* considerando que estamos trabalhando com requisições, ao requisitar o cliente o mesmo deverá trazer junto sua lista de chamados,
	e cada chamado deverá trazer junto seu cliente, causando assim o loop.
	Chamamos isso de problema de serialização, esta anotação evita isto */
	@OneToMany(mappedBy = "cliente")
	private List<Chamado> chamados = new ArrayList<>();

	public Cliente() {
		super();
		addPerfil(Perfil.CLIENTE);
	}

	public Cliente(Integer id, String nome, String cpf, String email, String senha) {
		super(id, nome, cpf, email, senha);
		addPerfil(Perfil.CLIENTE);
	}
	
	/*
	 * Construtor utilizado para converter o ObjetoDTO no Objeto
	 */
	public Cliente(ClienteDTO objDTO) {
		super();
		this.id = objDTO.getId();
		this.nome = objDTO.getNome();
		this.cpf = objDTO.getCpf();
		this.email = objDTO.getEmail();
		this.senha = objDTO.getSenha();
		this.perfis = objDTO.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
		this.dataCriacao = objDTO.getDataCriacao();
	}

	public List<Chamado> getChamados() {
		return chamados;
	}

	public void setChamados(List<Chamado> chamados) {
		this.chamados = chamados;
	}

}
