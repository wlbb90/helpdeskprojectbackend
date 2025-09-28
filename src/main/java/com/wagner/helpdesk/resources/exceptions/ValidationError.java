package com.wagner.helpdesk.resources.exceptions;

import java.util.ArrayList;
import java.util.List;

import com.wagner.helpdesk.service.exceptions.FieldMessage;

/**
 * Representa um erro de validação em requisições.
 *
 * <p>
 * Esta classe estende {@link StandardError} e adiciona uma lista de
 * {@link FieldMessage}, permitindo armazenar múltiplos erros de campos
 * específicos enviados em uma requisição, por exemplo, durante a validação
 * de DTOs.
 * </p>
 *
 * <p>
 * É utilizada principalmente para capturar e retornar detalhes de validação
 * quando algum campo enviado pelo usuário não atende às regras de negócio ou
 * anotações de validação do Spring.
 * </p>
 */
public class ValidationError extends StandardError {

    /** Serial para controle de versão da classe em operações de serialização. */
    private static final long serialVersionUID = 1L;

    /** Lista de erros de campos, cada um representado por um {@link FieldMessage}. */
    private List<FieldMessage> errors = new ArrayList<>();

    /**
     * Construtor padrão.
     */
    public ValidationError() {
        super();
    }

    /**
     * Construtor completo.
     *
     * @param timestamp momento em que o erro ocorreu (em milissegundos)
     * @param status código HTTP do erro
     * @param error tipo de erro resumido
     * @param message mensagem detalhada do erro
     * @param path caminho da requisição que gerou o erro
     */
    public ValidationError(Long timestamp, Integer status, String error, String message, String path) {
        super(timestamp, status, error, message, path);
    }

    /**
     * Retorna a lista de erros de campos.
     *
     * @return lista de {@link FieldMessage}
     */
    public List<FieldMessage> getErrors() {
        return errors;
    }

    /**
     * Adiciona um novo erro de campo à lista.
     *
     * @param fieldName nome do campo que gerou o erro
     * @param message mensagem de erro associada ao campo
     */
    public void addErrors(String fieldName, String message) {
        this.errors.add(new FieldMessage(fieldName, message));
    }
}
