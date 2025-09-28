package com.wagner.helpdesk.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.wagner.helpdesk.domain.dtos.ClienteDTO;
import com.wagner.helpdesk.domain.enums.Perfil;

/**
 * Entidade {@code Cliente} que representa um cliente no sistema de helpdesk.
 *
 * <p>
 * Herda de {@link Pessoa}, possuindo todas as informações básicas como:
 * ID, nome, CPF, email, senha e perfis (roles).
 * </p>
 *
 * <p>
 * Um {@code Cliente} pode ter vários {@link Chamado} associados.
 * A lista de chamados é ignorada na serialização JSON para evitar loops
 * de referência entre Cliente e Chamado.
 * </p>
 */
@Entity
public class Cliente extends Pessoa {

    private static final long serialVersionUID = 1L;

    /**
     * Lista de chamados associados ao cliente.
     *
     * <p>
     * A anotação {@link JsonIgnore} evita problemas de serialização
     * quando o cliente e os chamados referenciam-se mutuamente.
     * </p>
     */
    @JsonIgnore
    @OneToMany(mappedBy = "cliente")
    private List<Chamado> chamados = new ArrayList<>();

    /**
     * Construtor padrão.
     *
     * <p>
     * Adiciona automaticamente o perfil {@link Perfil#CLIENTE} ao criar um cliente.
     * </p>
     */
    public Cliente() {
        super();
        addPerfil(Perfil.CLIENTE);
    }

    /**
     * Construtor com parâmetros.
     *
     * @param id    identificador do cliente
     * @param nome  nome do cliente
     * @param cpf   CPF do cliente
     * @param email email do cliente
     * @param senha senha do cliente
     */
    public Cliente(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.CLIENTE);
    }

    /**
     * Construtor que converte um {@link ClienteDTO} em {@code Cliente}.
     *
     * <p>
     * Permite criar um objeto {@code Cliente} a partir de um DTO,
     * copiando todos os campos e convertendo os perfis para seus códigos.
     * </p>
     *
     * @param objDTO objeto DTO contendo os dados do cliente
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

    /**
     * Retorna a lista de chamados associados ao cliente.
     *
     * @return lista de {@link Chamado}
     */
    public List<Chamado> getChamados() {
        return chamados;
    }

    /**
     * Define a lista de chamados associados ao cliente.
     *
     * @param chamados lista de chamados
     */
    public void setChamados(List<Chamado> chamados) {
        this.chamados = chamados;
    }
}
