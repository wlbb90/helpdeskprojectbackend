package com.wagner.helpdesk.resources.exceptions;

import java.io.Serializable;

/**
 * Representa a estrutura padrão de erro que será retornada em respostas HTTP.
 *
 * <p>
 * Esta classe é utilizada como base para mensagens de erro em APIs REST,
 * incluindo informações como timestamp, código HTTP, tipo de erro, mensagem detalhada
 * e o path da requisição que gerou o erro.
 * </p>
 *
 * <p>
 * Pode ser estendida por classes mais específicas, como {@link ValidationError},
 * para incluir informações adicionais.
 * </p>
 */
public class StandardError implements Serializable {

    /** Serial para controle de versão da classe em operações de serialização. */
    private static final long serialVersionUID = 1L;

    /** Momento em que o erro ocorreu, em milissegundos desde 1970. */
    private Long timestamp;

    /** Código HTTP do erro (ex: 404, 500, 400, etc.). */
    private Integer status;

    /** Tipo resumido do erro (ex: "Não encontrado", "Erro de validação"). */
    private String error;

    /** Mensagem detalhada do erro, explicando a causa ou contexto. */
    private String message;

    /** Caminho da requisição que gerou o erro (ex: "/clientes/1"). */
    private String path;

    /**
     * Construtor padrão.
     */
    public StandardError() {
        super();
    }

    /**
     * Construtor completo.
     *
     * @param timestamp momento em que o erro ocorreu
     * @param status código HTTP do erro
     * @param error tipo resumido do erro
     * @param message mensagem detalhada do erro
     * @param path caminho da requisição que gerou o erro
     */
    public StandardError(Long timestamp, Integer status, String error, String message, String path) {
        super();
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
