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

/**
 * Data Transfer Object (DTO) para representar os dados de um Cliente.
 *
 * <p>
 * Esta classe é usada para transferir dados do cliente entre a camada de
 * apresentação (API/REST) e a camada de persistência/serviço do sistema.
 * Ela contém informações básicas do cliente e permite o controle dos perfis de
 * acesso.
 * </p>
 *
 * <p>
 * Autor: Wagner Braga
 * </p>
 */
public class ClienteDTO implements Serializable {

    /** Serial version UID para Serializable. */
    private static final long serialVersionUID = 1L;

    /** Identificador único do cliente. */
    protected Integer id;

    /** Nome do cliente. */
    @NotNull(message = "Campo NOME é requerido")
    protected String nome;

    /** CPF do cliente. */
    @NotNull(message = "Campo CPF é requerido")
    protected String cpf;

    /** Email do cliente. */
    @NotNull(message = "Campo EMAIL é requerido")
    protected String email;

    /** Senha do cliente. */
    @NotNull(message = "Campo SENHA é requerido")
    protected String senha;

    /** Perfis de acesso do cliente, armazenados como códigos de enum. */
    protected Set<Integer> perfis = new HashSet<>();

    /** Data de criação do registro do cliente. */
    @JsonFormat(pattern = "dd/MM/yyyy")
    protected LocalDate dataCriacao = LocalDate.now();

    /**
     * Construtor padrão.
     *
     * <p>
     * Inicializa o perfil padrão como CLIENTE.
     * </p>
     */
    public ClienteDTO() {
        super();
        addPerfil(Perfil.CLIENTE);
    }

    /**
     * Construtor que recebe um objeto {@link Cliente} e cria um DTO correspondente.
     *
     * @param obj o objeto Cliente a ser convertido em DTO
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

    /** @return o id do cliente */
    public Integer getId() {
        return id;
    }

    /** @param id define o id do cliente */
    public void setId(Integer id) {
        this.id = id;
    }

    /** @return o nome do cliente */
    public String getNome() {
        return nome;
    }

    /** @param nome define o nome do cliente */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /** @return o CPF do cliente */
    public String getCpf() {
        return cpf;
    }

    /** @param cpf define o CPF do cliente */
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    /** @return o email do cliente */
    public String getEmail() {
        return email;
    }

    /** @param email define o email do cliente */
    public void setEmail(String email) {
        this.email = email;
    }

    /** @return a senha do cliente */
    public String getSenha() {
        return senha;
    }

    /** @param senha define a senha do cliente */
    public void setSenha(String senha) {
        this.senha = senha;
    }

    /** 
     * @return os perfis do cliente como enum {@link Perfil} 
     */
    public Set<Perfil> getPerfis() {
        return perfis.stream().map(x -> Perfil.toEnum(x)).collect(Collectors.toSet());
    }

    /** 
     * Adiciona um perfil ao cliente.
     * 
     * @param perfil perfil a ser adicionado
     */
    public void addPerfil(Perfil perfil) {
        this.perfis.add(perfil.getCodigo());
    }

    /** @return a data de criação do registro */
    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    /** @param dataCriacao define a data de criação do registro */
    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
