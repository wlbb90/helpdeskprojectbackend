package com.wagner.helpdesk.domain.dtos;

/**
 * Data Transfer Object (DTO) para representar credenciais de autenticação.
 *
 * <p>
 * Esta classe é usada para transferir os dados de login (email e senha) entre
 * a camada de apresentação (API/REST) e a camada de autenticação do sistema.
 * </p>
 *
 * <p>
 * Autor: Wagner Braga
 * </p>
 */
public class CredenciaisDTO {

    /** Email do usuário para autenticação. */
    private String email;

    /** Senha do usuário para autenticação. */
    private String senha;

    /**
     * Retorna o email do usuário.
     *
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Define o email do usuário.
     *
     * @param email email a ser definido
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Retorna a senha do usuário.
     *
     * @return senha
     */
    public String getSenha() {
        return senha;
    }

    /**
     * Define a senha do usuário.
     *
     * @param senha senha a ser definida
     */
    public void setSenha(String senha) {
        this.senha = senha;
    }
}
