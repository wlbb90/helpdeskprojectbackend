package com.wagner.helpdesk.domain.dtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.enums.Perfil;


public class ClienteDTO implements Serializable {
	
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The id. */
	protected Integer id;
	
	/** The nome. */
	@NotNull(message = "Campo NOME é requerido")
	protected String nome;
	
	/** The cpf. */
	@NotNull(message = "Campo CPF é requerido")
	protected String cpf;
	
	/** The email. */
	@NotNull(message = "Campo EMAIL é requerido")
	protected String email;
	
	/** The senha. */
	@NotNull(message = "Campo SENHA é requerido")
	protected String senha;
	
	/** The perfis. */
	protected Set<Integer> perfis = new HashSet<>();

	/** The data criacao. */
	@JsonFormat(pattern = "dd/MM/yyyy")
	protected LocalDate dataCriacao = LocalDate.now();

	/**
	 * Instantiates a new cliente DTO.
	 */
	public ClienteDTO() {
		super();
		addPerfil(Perfil.CLIENTE);
	}

	/**
	 * Instantiates a new cliente DTO.
	 *
	 * @param obj the obj
	 */
	public ClienteDTO(Cliente obj) {
		super();
		this.id = obj.getId();
		this.nome = obj.getNome();
		this.cpf = obj.getCpf();
		this.email = obj.getEmail();
		this.senha = obj.getSenha();
		this.perfis = obj.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
		this.dataCriacao = obj.getDataCriacao();
		addPerfil(Perfil.CLIENTE);
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Gets the nome.
	 *
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * Sets the nome.
	 *
	 * @param nome the new nome
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Gets the cpf.
	 *
	 * @return the cpf
	 */
	public String getCpf() {
		return cpf;
	}

	/**
	 * Sets the cpf.
	 *
	 * @param cpf the new cpf
	 */
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	/**
	 * Gets the email.
	 *
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Sets the email.
	 *
	 * @param email the new email
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Gets the senha.
	 *
	 * @return the senha
	 */
	public String getSenha() {
		return senha;
	}

	/**
	 * Sets the senha.
	 *
	 * @param senha the new senha
	 */
	public void setSenha(String senha) {
		this.senha = senha;
	}

	/**
	 * Gets the perfis.
	 *
	 * @return the perfis
	 */
	public Set<Perfil> getPerfis() {
		return perfis.stream().map(x -> Perfil.toEnum(x)).collect(Collectors.toSet()); // feito desta forma para retornaro perfil ao invés do código
	}

	/**
	 * Adds the perfil.
	 *
	 * @param perfil the perfil
	 */
	public void addPerfil(Perfil perfil) {
		this.perfis.add(perfil.getCodigo());
	}

	/**
	 * Gets the data criacao.
	 *
	 * @return the data criacao
	 */
	public LocalDate getDataCriacao() {
		return dataCriacao;
	}

	/**
	 * Sets the data criacao.
	 *
	 * @param dataCriacao the new data criacao
	 */
	public void setDataCriacao(LocalDate dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
}
