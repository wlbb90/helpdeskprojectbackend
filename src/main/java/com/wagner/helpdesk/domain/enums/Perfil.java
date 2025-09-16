package com.wagner.helpdesk.domain.enums;

/**
 * Enumeração {@code Perfil} representa os perfis de acesso disponíveis no sistema.
 *
 * <p>
 * Cada perfil possui um código fixo e uma descrição (role) usada pelo Spring Security.
 * A enumeração permite controlar permissões de usuários (ADMIN, CLIENTE, TECNICO).
 * </p>
 * 
 * Perfis disponíveis:
 * <ul>
 *   <li>{@link #ADMIN} - Perfil de administrador, com todos os privilégios do sistema.</li>
 *   <li>{@link #CLIENTE} - Perfil de cliente, com acesso limitado às próprias solicitações.</li>
 *   <li>{@link #TECNICO} - Perfil de técnico, com acesso a chamados e tarefas técnicas.</li>
 * </ul>
 *
 * <p>Autor: Wagner Braga</p>
 */
public enum Perfil {

    /** Perfil de administrador. */
    ADMIN(0, "ROLE_ADMIN"),

    /** Perfil de cliente. */
    CLIENTE(1, "ROLE_CLIENTE"),

    /** Perfil de técnico. */
    TECNICO(2, "ROLE_TECNICO");

    /** Código numérico fixo do perfil. */
    private Integer codigo;

    /** Descrição textual do perfil (role do Spring Security). */
    private String descricao;

    /**
     * Construtor da enumeração.
     *
     * @param codigo    código fixo do perfil
     * @param descricao descrição do perfil (role)
     */
    private Perfil(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    /**
     * Obtém o código do perfil.
     *
     * @return código fixo do perfil
     */
    public Integer getCodigo() {
        return codigo;
    }

    /**
     * Obtém a descrição do perfil.
     *
     * @return descrição do perfil (role)
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Converte um código numérico em sua constante {@link Perfil} correspondente.
     *
     * <p>
     * Este método permite transformar um código (Integer) em sua constante de enum correspondente.
     * Se o código não existir, lança {@link IllegalArgumentException}.
     * </p>
     *
     * @param codigo código do perfil
     * @return constante {@link Perfil} correspondente ao código
     * @throws IllegalArgumentException se o código não for válido
     */
    public static Perfil toEnum(Integer codigo) {
        if (codigo == null) {
            return null;
        }

        for (Perfil x : Perfil.values()) {
            if (codigo.equals(x.getCodigo())) {
                return x;
            }
        }

        throw new IllegalArgumentException("Perfil Inválido");
    }
}
