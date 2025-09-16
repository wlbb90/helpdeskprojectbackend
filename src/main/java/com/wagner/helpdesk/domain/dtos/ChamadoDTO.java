package com.wagner.helpdesk.domain.dtos;

import java.io.Serializable;
import java.time.LocalDate;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wagner.helpdesk.domain.Chamado;

/**
 * Data Transfer Object (DTO) para representar os dados de um Chamado.
 *
 * <p>
 * Esta classe é utilizada para transferir informações de Chamados entre a camada
 * de apresentação (API/REST) e a camada de serviço/persistência do sistema.
 * Inclui informações básicas sobre o chamado, seu técnico e cliente associados,
 * priorizando a exibição de IDs e nomes ao invés de objetos completos.
 * </p>
 *
 * <p>
 * Autor: Wagner Braga
 * </p>
 */
public class ChamadoDTO implements Serializable {

    /** Serial version UID para Serializable. */
    private static final long serialVersionUID = 1L;

    /** Identificador único do chamado. */
    private Integer id;

    /** Data de abertura do chamado. */
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataAbertura = LocalDate.now();

    /** Data de fechamento do chamado. */
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataFechamento;

    /** Código da prioridade do chamado. */
    @NotNull(message = "O campo PRIORIDADE é requerido")
    private Integer prioridade;

    /** Código do status do chamado. */
    @NotNull(message = "O campo STATUS é requerido")
    private Integer status;

    /** Título do chamado. */
    @NotNull(message = "O campo TÍTULO é requerido")
    private String titulo;

    /** Observações do chamado. */
    @NotNull(message = "O campo OBSERVAÇÕES é requerido")
    private String observacoes;

    /** ID do técnico responsável pelo chamado. */
    @NotNull(message = "O campo TÉCNICO é requerido")
    private Integer tecnico;

    /** ID do cliente que abriu o chamado. */
    @NotNull(message = "O campo CLIENTE é requerido")
    private Integer cliente;

    /** Nome do técnico responsável. */
    private String nomeTecnico;

    /** Nome do cliente que abriu o chamado. */
    private String nomeCliente;

    /** Construtor padrão. */
    public ChamadoDTO() {
        super();
    }

    /**
     * Construtor que recebe um objeto {@link Chamado} e cria um DTO correspondente.
     *
     * <p>
     * Ao invés de incluir os objetos completos de Técnico e Cliente, o DTO inclui
     * apenas seus IDs e nomes para evitar sobrecarga de dados e problemas de
     * serialização.
     * </p>
     *
     * @param obj o objeto Chamado a ser convertido em DTO
     */
    public ChamadoDTO(Chamado obj) {
        this.id = obj.getId();
        this.dataAbertura = obj.getDataAbertura();
        this.dataFechamento = obj.getDataFechamento();
        this.prioridade = obj.getPrioridade().getCodigo();
        this.status = obj.getStatus().getCodigo();
        this.titulo = obj.getTitulo();
        this.observacoes = obj.getObservacoes();

        // IDs e nomes para exibição simplificada
        this.tecnico = obj.getTecnico().getId();
        this.cliente = obj.getCliente().getId();
        this.nomeCliente = obj.getCliente().getNome();
        this.nomeTecnico = obj.getTecnico().getNome();
    }

    /** @return o id do chamado */
    public Integer getId() {
        return id;
    }

    /** @param id define o id do chamado */
    public void setId(Integer id) {
        this.id = id;
    }

    /** @return a data de abertura do chamado */
    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    /** @param dataAbertura define a data de abertura do chamado */
    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    /** @return a data de fechamento do chamado */
    public LocalDate getDataFechamento() {
        return dataFechamento;
    }

    /** @param dataFechamento define a data de fechamento do chamado */
    public void setDataFechamento(LocalDate dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    /** @return o código da prioridade do chamado */
    public Integer getPrioridade() {
        return prioridade;
    }

    /** @param prioridade define a prioridade do chamado */
    public void setPrioridade(Integer prioridade) {
        this.prioridade = prioridade;
    }

    /** @return o código do status do chamado */
    public Integer getStatus() {
        return status;
    }

    /** @param status define o status do chamado */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /** @return o título do chamado */
    public String getTitulo() {
        return titulo;
    }

    /** @param titulo define o título do chamado */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /** @return as observações do chamado */
    public String getObservacoes() {
        return observacoes;
    }

    /** @param observacoes define as observações do chamado */
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    /** @return o ID do técnico responsável */
    public Integer getTecnico() {
        return tecnico;
    }

    /** @param tecnico define o ID do técnico responsável */
    public void setTecnico(Integer tecnico) {
        this.tecnico = tecnico;
    }

    /** @return o ID do cliente que abriu o chamado */
    public Integer getCliente() {
        return cliente;
    }

    /** @param cliente define o ID do cliente que abriu o chamado */
    public void setCliente(Integer cliente) {
        this.cliente = cliente;
    }

    /** @return o nome do técnico responsável */
    public String getNomeTecnico() {
        return nomeTecnico;
    }

    /** @param nomeTecnico define o nome do técnico responsável */
    public void setNomeTecnico(String nomeTecnico) {
        this.nomeTecnico = nomeTecnico;
    }

    /** @return o nome do cliente que abriu o chamado */
    public String getNomeCliente() {
        return nomeCliente;
    }

    /** @param nomeCliente define o nome do cliente que abriu o chamado */
    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }
}
