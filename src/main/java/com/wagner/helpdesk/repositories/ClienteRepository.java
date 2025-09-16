package com.wagner.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wagner.helpdesk.domain.Cliente;

/**
 * Repositório para a entidade {@link Cliente}.
 *
 * <p>
 * Estende {@link JpaRepository}, fornecendo métodos padrão para operações CRUD:
 * salvar, buscar por ID, listar todos, deletar, entre outros.
 * </p>
 *
 * <p>
 * O parâmetro {@code Cliente} indica o tipo da entidade, e {@code Integer} indica o tipo do ID.
 * </p>
 *
 * <p>
 * Não há métodos personalizados definidos aqui, mas é possível adicionar consultas específicas
 * caso seja necessário, por exemplo, buscar por CPF ou e-mail herdados de {@link PessoaRepository}.
 * </p>
 */
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

}
