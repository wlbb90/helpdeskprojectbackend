package com.wagner.helpdesk.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wagner.helpdesk.domain.Pessoa;

/**
 * Repositório para a entidade {@link Pessoa}.
 *
 * <p>
 * Estende {@link JpaRepository}, fornecendo métodos padrão para operações CRUD:
 * salvar, buscar por ID, listar todos, deletar, entre outros.
 * </p>
 *
 * <p>
 * Inclui métodos personalizados para buscar uma pessoa pelo CPF ou e-mail.
 * </p>
 *
 * <p>
 * O parâmetro {@code Pessoa} indica o tipo da entidade, e {@code Integer} indica o tipo do ID.
 * </p>
 */
public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {

    /**
     * Busca uma pessoa pelo CPF.
     *
     * @param cpf CPF da pessoa
     * @return {@link Optional} contendo a pessoa se encontrada, ou vazio caso contrário
     */
    Optional<Pessoa> findByCpf(String cpf);

    /**
     * Busca uma pessoa pelo e-mail.
     *
     * @param email e-mail da pessoa
     * @return {@link Optional} contendo a pessoa se encontrada, ou vazio caso contrário
     */
    Optional<Pessoa> findByEmail(String email);
}
