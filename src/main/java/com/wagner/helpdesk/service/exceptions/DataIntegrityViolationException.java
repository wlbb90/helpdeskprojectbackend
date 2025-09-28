package com.wagner.helpdesk.service.exceptions;

/**
 * Exceção personalizada lançada quando ocorre violação de integridade de dados
 * no sistema.
 *
 * <p>
 * Exemplos de uso:
 * <ul>
 *   <li>Tentar deletar um cliente ou técnico que possui chamados vinculados.</li>
 *   <li>Tentar inserir CPF ou e-mail duplicado.</li>
 * </ul>
 * </p>
 *
 * <p>
 * Estende {@link RuntimeException}, portanto é uma exceção não verificada (unchecked).
 * </p>
 */
public class DataIntegrityViolationException extends RuntimeException {

    /** Identificador de versão da serialização da classe. */
    private static final long serialVersionUID = 1L;

    /**
     * Construtor que aceita uma mensagem de erro e uma causa (exceção original).
     *
     * @param message Mensagem de erro descritiva.
     * @param cause   Exceção original que gerou esta exceção.
     */
    public DataIntegrityViolationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construtor que aceita apenas uma mensagem de erro.
     *
     * @param message Mensagem de erro descritiva.
     */
    public DataIntegrityViolationException(String message) {
        super(message);
    }
}
