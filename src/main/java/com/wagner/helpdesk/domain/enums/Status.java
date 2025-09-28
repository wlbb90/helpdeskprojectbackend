package com.wagner.helpdesk.domain.enums;

/**
 * Enumeração {@code Status} representa os possíveis estados de um chamado no sistema de helpdesk.
 *
 * <p>
 * Cada status possui um código fixo e uma descrição textual, garantindo que a ordem e os valores permaneçam consistentes,
 * mesmo se novos status forem adicionados no futuro.
 * </p>
 *
 * Status disponíveis:
 * <ul>
 *   <li>{@link #ABERTO} - Chamado recém-criado, ainda não iniciado.</li>
 *   <li>{@link #ANDAMENTO} - Chamado em andamento, sendo tratado pelo técnico.</li>
 *   <li>{@link #ENCERRADO} - Chamado concluído e encerrado.</li>
 * </ul>
 * 
 * <p>Autor: Wagner Braga</p>
 */
public enum Status {

    /** Chamado recém-criado, ainda não iniciado. */
    ABERTO(0, "ABERTO"),

    /** Chamado em andamento, sendo tratado pelo técnico. */
    ANDAMENTO(1, "ANDAMENTO"),

    /** Chamado concluído e encerrado. */
    ENCERRADO(2, "ENCERRADO");

    /** Código numérico fixo do status. */
    private Integer codigo;

    /** Descrição textual do status. */
    private String descricao;

    /**
     * Construtor da enumeração.
     *
     * @param codigo    código fixo do status
     * @param descricao descrição textual do status
     */
    private Status(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    /**
     * Obtém o código do status.
     *
     * @return código fixo do status
     */
    public Integer getCodigo() {
        return codigo;
    }

    /**
     * Obtém a descrição do status.
     *
     * @return descrição textual do status
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Converte um código numérico para o correspondente {@link Status}.
     *
     * <p>
     * Este método permite transformar um código (Integer) em sua constante de enum correspondente.
     * Se o código não corresponder a nenhum status definido, lança {@link IllegalArgumentException}.
     * </p>
     *
     * @param codigo código do status
     * @return constante {@link Status} correspondente ao código
     * @throws IllegalArgumentException se o código não for válido
     */
    public static Status toEnum(Integer codigo) {
        if (codigo == null) {
            return null;
        }

        for (Status x : Status.values()) {
            if (codigo.equals(x.getCodigo())) {
                return x;
            }
        }

        throw new IllegalArgumentException("Status Inválido");
    }
}
