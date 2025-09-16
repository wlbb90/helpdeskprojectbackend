package com.wagner.helpdesk.domain.dtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.enums.Perfil;

/**
 * Data Transfer Object (DTO) para a entidade {@link Tecnico}.
 *
 * <p>
 * Esta classe é usada para transferir dados de técnicos entre a camada de 
 * apresentação (API/REST) e a camada de serviço, sem expor a entidade completa.
 * </p>
 *
 * <p>
 * Contém validações básicas para campos obrigatórios e mantém informações como:
 * ID, nome, CPF, email, senha, perfis e data de criação.
 * </p>
 *
 * <p>
 * Autor: Wagner Braga
 * </p>
 */
public class TecnicoDTO implements Serializable {

    /** Serial version UID para Serializable. */
    private static final long serialVersionUID = 1L;

    /** Identificador do técnico. */
    protected Integer id;

    /** Nome do técnico. Obrigatório. */
    @NotNull(message = "Campo NOME é requerido")
    protected String nome;

    /** CPF do técnico. Obrigatório. */
    @NotNull(message = "Campo CPF é requerido")
    protected String cpf;

    /** Email do técnico. Obrigatório. */
    @NotNull(message = "Campo EMAIL é requerido")
    protected String email;

    /** Senha do técnico. Obrigatório. */
    @NotNull(message = "Campo SENHA é requerido")
    protected String senha;

    /** Conjunto de perfis do técnico, armazenados como códigos. */
    protected Set<Integer> perfis = new HashSet<>();

    /** Data de criação do técnico. */
    @JsonFormat(pattern = "dd/MM/yyyy")
    protected LocalDate dataCriacao = LocalDate.now();

    /**
     * Construtor padrão.
     *
     * <p>
     * Inicializa o DTO com o perfil {@link Perfil#TECNICO} por padrão.
     * </p>
     */
    public TecnicoDTO() {
        super();
        addPerfil(Perfil.TECNICO);
    }

    /**
     * Construtor que converte uma entidade {@link Tecnico} em {@link TecnicoDTO}.
     *
     * @param objDTO objeto Técnico a ser convertido
     */
    public TecnicoDTO(Tecnico objDTO) {
        super();
        this.id = objDTO.getId();
        this.nome = objDTO.getNome();
        this.cpf = objDTO.getCpf();
        this.email = objDTO.getEmail();
        this.senha = objDTO.getSenha();
        this.perfis = objDTO.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
        this.dataCriacao = objDTO.getDataCriacao();
        addPerfil(Perfil.TECNICO);
    }

    /** @return id do técnico */
    public Integer getId() {
        return id;
    }

    /** @param id novo id do técnico */
    public void setId(Integer id) {
        this.id = id;
    }

    /** @return nome do técnico */
    public String getNome() {
        return nome;
    }

    /** @param nome novo nome do técnico */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /** @return CPF do técnico */
    public String getCpf() {
        return cpf;
    }

    /** @param cpf novo CPF do técnico */
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    /** @return email do técnico */
    public String getEmail() {
        return email;
    }

    /** @param email novo email do técnico */
    public void setEmail(String email) {
        this.email = email;
    }

    /** @return senha do técnico */
    public String getSenha() {
        return senha;
    }

    /** @param senha nova senha do técnico */
    public void setSenha(String senha) {
        this.senha = senha;
    }

    /**
     * Retorna os perfis do técnico como enum {@link Perfil}.
     *
     * @return conjunto de perfis
     */
    public Set<Perfil> getPerfis() {
        return perfis.stream().map(x -> Perfil.toEnum(x)).collect(Collectors.toSet());
    }

    /**
     * Adiciona um perfil ao técnico.
     *
     * @param perfil perfil a ser adicionado
     */
    public void addPerfil(Perfil perfil) {
        this.perfis.add(perfil.getCodigo());
    }

    /** @return data de criação do técnico */
    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    /** @param dataCriacao nova data de criação do técnico */
    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
