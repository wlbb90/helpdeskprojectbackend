package com.wagner.helpdesk.domain.enums;

/**
 * Enumeração {@code Prioridade} representa os níveis de prioridade de um chamado no sistema de helpdesk.
 *
 * <p>
 * Cada prioridade possui um código fixo e uma descrição textual, garantindo que a ordem e os valores permaneçam consistentes,
 * mesmo se novos níveis forem adicionados no futuro.
 * </p>
 *
 * Prioridades disponíveis:
 * <ul>
 *   <li>{@link #BAIXA} - Chamado com prioridade baixa, pode ser tratado com menor urgência.</li>
 *   <li>{@link #MEDIA} - Chamado com prioridade média, requer atenção moderada.</li>
 *   <li>{@link #ALTA} - Chamado com prioridade alta, requer ação imediata.</li>
 * </ul>
 * 
 * <p>Autor: Wagner Braga</p>
 */
public enum Prioridade {

    /** Chamado com prioridade baixa. */
    BAIXA(0, "BAIXA"),

    /** Chamado com prioridade média. */
    MEDIA(1, "MEDIA"),

    /** Chamado com prioridade alta. */
    ALTA(2, "ALTA");

    /** Código numérico fixo da prioridade. */
    private Integer codigo;

    /** Descrição textual da prioridade. */
    private String descricao;

    /**
     * Construtor da enumeração.
     *
     * @param codigo    código fixo da prioridade
     * @param descricao descrição textual da prioridade
     */
    private Prioridade(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    /**
     * Obtém o código da prioridade.
     *
     * @return código fixo da prioridade
     */
    public Integer getCodigo() {
        return codigo;
    }

    /**
     * Obtém a descrição da prioridade.
     *
     * @return descrição textual da prioridade
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Converte um código numérico para a constante {@link Prioridade} correspondente.
     *
     * <p>
     * Este método permite transformar um código (Integer) em sua constante de enum correspondente.
     * Se o código não corresponder a nenhuma prioridade definida, lança {@link IllegalArgumentException}.
     * </p>
     *
     * @param codigo código da prioridade
     * @return constante {@link Prioridade} correspondente ao código
     * @throws IllegalArgumentException se o código não for válido
     */
    public static Prioridade toEnum(Integer codigo) {
        if (codigo == null) {
            return null;
        }

        for (Prioridade x : Prioridade.values()) {
            if (codigo.equals(x.getCodigo())) {
                return x;
            }
        }

        throw new IllegalArgumentException("Prioridade Inválida");
    }
}
