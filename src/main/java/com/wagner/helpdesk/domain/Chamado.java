package com.wagner.helpdesk.domain;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wagner.helpdesk.domain.dtos.ChamadoDTO;
import com.wagner.helpdesk.domain.enums.Prioridade;
import com.wagner.helpdesk.domain.enums.Status;


@Entity
public class Chamado implements Serializable{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The id. */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	/** The data abertura. */
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate dataAbertura = LocalDate.now();
	
	/** The data fechamento. */
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate dataFechamento;
	
	/** The prioridade. */
	private Prioridade prioridade;
	
	/** The status. */
	private Status status;
	
	/** The titulo. */
	private String titulo;
	
	/** The observacoes. */
	private String observacoes;
	
	/** The tecnico. */
	@ManyToOne
	@JoinColumn(name = "tecnico_id")
	private Tecnico tecnico;
	
	/** The cliente. */
	@ManyToOne
	@JoinColumn(name = "cliente_id")
	private Cliente cliente;
	
	
	/**
	 * Instantiates a new chamado.
	 */
	public Chamado() {
		super();
	}


	/**
	 * Instantiates a new chamado.
	 *
	 * @param id the id
	 * @param prioridade the prioridade
	 * @param status the status
	 * @param titulo the titulo
	 * @param observacoes the observacoes
	 * @param tecnico the tecnico
	 * @param cliente the cliente
	 */
	public Chamado(Integer id, Prioridade prioridade, Status status,
			String titulo, String observacoes, Tecnico tecnico, Cliente cliente) {
		super();
		this.id = id;

		this.prioridade = prioridade;
		this.status = status;
		this.titulo = titulo;
		this.observacoes = observacoes;
		this.tecnico = tecnico;
		this.cliente = cliente;
	}
	
	
	/*
	 * Construtor utilizado para converter o ObjetoDTO no Objeto
	 */
	public Chamado(ChamadoDTO objDTO) {
		this.id = objDTO.getId();
		this.dataAbertura = objDTO.getDataAbertura();
		this.dataFechamento = objDTO.getDataFechamento();
		this.prioridade = Prioridade.toEnum(objDTO.getPrioridade());
		this.status = Status.toEnum(objDTO.getStatus());
		this.titulo = objDTO.getTitulo();
		this.observacoes = objDTO.getObservacoes();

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
	 * Gets the prioridade.
	 *
	 * @return the prioridade
	 */
	public Prioridade getPrioridade() {
		return prioridade;
	}


	/**
	 * Sets the prioridade.
	 *
	 * @param prioridade the new prioridade
	 */
	public void setPrioridade(Prioridade prioridade) {
		this.prioridade = prioridade;
	}


	/**
	 * Gets the status.
	 *
	 * @return the status
	 */
	public Status getStatus() {
		return status;
	}


	/**
	 * Sets the status.
	 *
	 * @param status the new status
	 */
	public void setStatus(Status status) {
		this.status = status;
	}


	/**
	 * Gets the titulo.
	 *
	 * @return the titulo
	 */
	public String getTitulo() {
		return titulo;
	}


	/**
	 * Sets the titulo.
	 *
	 * @param titulo the new titulo
	 */
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	/**
	 * Gets the observacoes.
	 *
	 * @return the observacoes
	 */
	public String getObservacoes() {
		return observacoes;
	}


	/**
	 * Sets the observacoes.
	 *
	 * @param observacoes the new observacoes
	 */
	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}


	/**
	 * Gets the tecnico.
	 *
	 * @return the tecnico
	 */
	public Tecnico getTecnico() {
		return tecnico;
	}


	/**
	 * Sets the tecnico.
	 *
	 * @param tecnico the new tecnico
	 */
	public void setTecnico(Tecnico tecnico) {
		this.tecnico = tecnico;
	}


	/**
	 * Gets the cliente.
	 *
	 * @return the cliente
	 */
	public Cliente getCliente() {
		return cliente;
	}


	/**
	 * Sets the cliente.
	 *
	 * @param cliente the new cliente
	 */
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}



	
	/**
	 * Gets the data abertura.
	 *
	 * @return the data abertura
	 */
	public LocalDate getDataAbertura() {
		return dataAbertura;
	}


	/**
	 * Sets the data abertura.
	 *
	 * @param dataAbertura the new data abertura
	 */
	public void setDataAbertura(LocalDate dataAbertura) {
		this.dataAbertura = dataAbertura;
	}


	/**
	 * Gets the data fechamento.
	 *
	 * @return the data fechamento
	 */
	public LocalDate getDataFechamento() {
		return dataFechamento;
	}


	/**
	 * Sets the data fechamento.
	 *
	 * @param dataFechamento the new data fechamento
	 */
	public void setDataFechamento(LocalDate dataFechamento) {
		this.dataFechamento = dataFechamento;
	}


	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}


	/**
	 * Equals.
	 *
	 * @param obj the obj
	 * @return true, if successful
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Chamado other = (Chamado) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}
	
	
}
