package com.wagner.helpdesk.domain;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wagner.helpdesk.domain.enums.Perfil;

/**
 * Classe abstrata {@code Pessoa} que serve como base para {@link Cliente} e {@link Tecnico}.
 *
 * <p>
 * Contém os atributos comuns a todas as pessoas no sistema de helpdesk, incluindo:
 * ID, nome, CPF, email, senha, perfis (roles) e data de criação.
 * </p>
 *
 * <p>
 * A classe é mapeada como entidade JPA e utiliza {@link ElementCollection} para armazenar
 * os perfis de cada pessoa em uma tabela separada.
 * </p>
 */
@Entity
public abstract class Pessoa implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Identificador único da pessoa no banco de dados. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer id;

    /** Nome da pessoa. */
    protected String nome;

    /** CPF da pessoa, único no sistema. */
    @Column(unique = true)
    protected String cpf;

    /** Email da pessoa, único no sistema. */
    @Column(unique = true)
    protected String email;

    /** Senha criptografada da pessoa. */
    protected String senha;

    /** Perfis (roles) da pessoa. */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "PERFIS")
    protected Set<Integer> perfis = new HashSet<>();

    /** Data de criação do registro da pessoa. */
    @JsonFormat(pattern = "dd/MM/yyyy")
    protected LocalDate dataCriacao = LocalDate.now();

    /**
     * Construtor padrão.
     *
     * <p>
     * Adiciona automaticamente o perfil {@link Perfil#CLIENTE} à pessoa.
     * </p>
     */
    public Pessoa() {
        super();
        addPerfil(Perfil.CLIENTE);
    }

    /**
     * Construtor com parâmetros.
     *
     * @param id    identificador da pessoa
     * @param nome  nome da pessoa
     * @param cpf   CPF da pessoa
     * @param email email da pessoa
     * @param senha senha da pessoa
     */
    public Pessoa(Integer id, String nome, String cpf, String email, String senha) {
        super();
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
        addPerfil(Perfil.CLIENTE);
    }

    // Getters e Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    /**
     * Retorna os perfis da pessoa como {@link Perfil}.
     *
     * @return conjunto de perfis
     */
    public Set<Perfil> getPerfis() {
        return perfis.stream().map(Perfil::toEnum).collect(Collectors.toSet());
    }

    /**
     * Adiciona um perfil à pessoa.
     *
     * @param perfil perfil a ser adicionado
     */
    public void addPerfil(Perfil perfil) {
        this.perfis.add(perfil.getCodigo());
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    // Equals e HashCode baseados em id e cpf

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((cpf == null) ? 0 : cpf.hashCode());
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
        Pessoa other = (Pessoa) obj;
        if (cpf == null) {
            if (other.cpf != null)
                return false;
        } else if (!cpf.equals(other.cpf))
            return false;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}
