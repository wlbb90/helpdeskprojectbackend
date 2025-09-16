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

/**
 * Classe {@code Chamado} representa uma solicitação de atendimento no sistema de helpdesk.
 *
 * <p>
 * Contém informações sobre prioridade, status, título, observações, datas de abertura e fechamento,
 * além de referências ao {@link Tecnico} responsável e ao {@link Cliente} solicitante.
 * </p>
 */
@Entity
public class Chamado implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Identificador único do chamado. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Data de abertura do chamado. */
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataAbertura = LocalDate.now();

    /** Data de fechamento do chamado. */
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataFechamento;

    /** Prioridade do chamado. */
    private Prioridade prioridade;

    /** Status atual do chamado. */
    private Status status;

    /** Título do chamado. */
    private String titulo;

    /** Observações adicionais do chamado. */
    private String observacoes;

    /** Técnico responsável pelo chamado. */
    @ManyToOne
    @JoinColumn(name = "tecnico_id")
    private Tecnico tecnico;

    /** Cliente solicitante do chamado. */
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    /**
     * Construtor padrão.
     */
    public Chamado() {
        super();
    }

    /**
     * Construtor com parâmetros.
     *
     * @param id          identificador do chamado
     * @param prioridade  prioridade do chamado
     * @param status      status atual
     * @param titulo      título do chamado
     * @param observacoes observações adicionais
     * @param tecnico     técnico responsável
     * @param cliente     cliente solicitante
     */
    public Chamado(Integer id, Prioridade prioridade, Status status, String titulo, String observacoes,
                   Tecnico tecnico, Cliente cliente) {
        super();
        this.id = id;
        this.prioridade = prioridade;
        this.status = status;
        this.titulo = titulo;
        this.observacoes = observacoes;
        this.tecnico = tecnico;
        this.cliente = cliente;
    }

    /**
     * Construtor que converte um {@link ChamadoDTO} em {@code Chamado}.
     *
     * @param objDTO objeto DTO do chamado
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

    // Getters e Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public void setTecnico(Tecnico tecnico) {
        this.tecnico = tecnico;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDate dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    // Equals e HashCode baseados em id

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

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
