package com.wagner.helpdesk.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.wagner.helpdesk.domain.dtos.TecnicoDTO;
import com.wagner.helpdesk.domain.enums.Perfil;

/**
 * Entidade {@code Tecnico} que representa um técnico no sistema de helpdesk.
 *
 * <p>
 * Herda de {@link Pessoa}, possuindo todas as informações básicas como:
 * ID, nome, CPF, email, senha e perfis (roles).
 * </p>
 *
 * <p>
 * Um {@code Tecnico} pode ter vários {@link Chamado} associados.
 * A lista de chamados é ignorada na serialização JSON para evitar loops
 * de referência entre Técnico e Chamado.
 * </p>
 */
@Entity
public class Tecnico extends Pessoa {

    private static final long serialVersionUID = 1L;

    /**
     * Lista de chamados associados ao técnico.
     *
     * <p>
     * A anotação {@link JsonIgnore} evita problemas de serialização
     * quando o técnico e os chamados referenciam-se mutuamente.
     * </p>
     */
    @JsonIgnore
    @OneToMany(mappedBy = "tecnico")
    private List<Chamado> chamados = new ArrayList<>();

    /**
     * Construtor padrão.
     *
     * <p>
     * Adiciona automaticamente o perfil {@link Perfil#TECNICO} ao criar um técnico.
     * </p>
     */
    public Tecnico() {
        super();
        addPerfil(Perfil.TECNICO);
    }

    /**
     * Construtor com parâmetros.
     *
     * @param id    identificador do técnico
     * @param nome  nome do técnico
     * @param cpf   CPF do técnico
     * @param email email do técnico
     * @param senha senha do técnico
     */
    public Tecnico(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.TECNICO);
    }

    /**
     * Construtor que converte um {@link TecnicoDTO} em {@code Tecnico}.
     *
     * <p>
     * Permite criar um objeto {@code Tecnico} a partir de um DTO,
     * copiando todos os campos e convertendo os perfis para seus códigos.
     * </p>
     *
     * @param obj objeto DTO contendo os dados do técnico
     */
    public Tecnico(TecnicoDTO obj) {
        super();
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.cpf = obj.getCpf();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();
        this.perfis = obj.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
        this.dataCriacao = obj.getDataCriacao();
    }

    /**
     * Retorna a lista de chamados associados ao técnico.
     *
     * @return lista de {@link Chamado}
     */
    public List<Chamado> getChamados() {
        return chamados;
    }

    /**
     * Define a lista de chamados associados ao técnico.
     *
     * @param chamados lista de chamados
     */
    public void setChamados(List<Chamado> chamados) {
        this.chamados = chamados;
    }
}
