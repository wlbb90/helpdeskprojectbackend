package com.wagner.helpdesk.service.exceptions;

/**
 * Exceção personalizada lançada quando um objeto buscado no sistema
 * não é encontrado no banco de dados.
 *
 * <p>
 * Estende {@link RuntimeException}, portanto é uma exceção não verificada
 * (unchecked exception). Pode ser usada para indicar falhas de busca de
 * entidades como {@link com.wagner.helpdesk.domain.Tecnico},
 * {@link com.wagner.helpdesk.domain.Cliente} ou {@link com.wagner.helpdesk.domain.Chamado}.
 * </p>
 */
public class ObjectNotFoundException extends RuntimeException {

    /** Identificador de versão da serialização da classe. */
    private static final long serialVersionUID = 1L;

    /**
     * Construtor que aceita uma mensagem de erro e uma causa (exceção original).
     *
     * @param message Mensagem de erro descritiva.
     * @param cause   Exceção original que gerou esta exceção.
     */
    public ObjectNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construtor que aceita apenas uma mensagem de erro.
     *
     * @param message Mensagem de erro descritiva.
     */
    public ObjectNotFoundException(String message) {
        super(message);
    }
}
