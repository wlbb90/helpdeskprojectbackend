package com.wagner.helpdesk.service.exceptions;

import java.io.Serializable;

/**
 * Classe utilizada para representar mensagens de erro específicas de campos
 * em validações de dados.
 *
 * <p>
 * Contém o nome do campo que gerou a falha de validação e a mensagem correspondente.
 * Pode ser utilizada, por exemplo, para retornar erros detalhados em respostas de APIs REST.
 * </p>
 *
 * <p>
 * Implementa {@link Serializable} para permitir que a classe seja convertida em
 * formato adequado para transporte, como JSON.
 * </p>
 */
public class FieldMessage implements Serializable {

    /** Identificador de versão da serialização da classe. */
    private static final long serialVersionUID = 1L;

    /** Nome do campo que causou a validação. */
    private String fieldName;

    /** Mensagem descrevendo o erro do campo. */
    private String message;

    /**
     * Construtor padrão.
     */
    public FieldMessage() {
        super();
    }

    /**
     * Construtor que inicializa o nome do campo e a mensagem de erro.
     *
     * @param fieldName Nome do campo que causou o erro.
     * @param message   Mensagem de erro detalhada.
     */
    public FieldMessage(String fieldName, String message) {
        super();
        this.fieldName = fieldName;
        this.message = message;
    }

    /**
     * Retorna o nome do campo que gerou o erro.
     *
     * @return Nome do campo.
     */
    public String getFieldName() {
        return fieldName;
    }

    /**
     * Define o nome do campo que gerou o erro.
     *
     * @param fieldName Nome do campo.
     */
    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    /**
     * Retorna a mensagem de erro associada ao campo.
     *
     * @return Mensagem de erro.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Define a mensagem de erro associada ao campo.
     *
     * @param message Mensagem de erro.
     */
    public void setMessage(String message) {
        this.message = message;
    }
}
