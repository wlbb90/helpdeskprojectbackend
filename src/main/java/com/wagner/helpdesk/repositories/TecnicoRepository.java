package com.wagner.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wagner.helpdesk.domain.Tecnico;

/**
 * Repositório para a entidade {@link Tecnico}.
 *
 * <p>
 * Estende {@link JpaRepository}, fornecendo métodos padrão para operações CRUD:
 * salvar, buscar por ID, listar todos, deletar, entre outros.
 * </p>
 *
 * <p>
 * Não é necessário implementar métodos manualmente para operações básicas,
 * o Spring Data JPA faz isso automaticamente.
 * </p>
 *
 * <p>
 * O parâmetro {@code Tecnico} indica o tipo da entidade, e {@code Integer} indica o tipo do ID.
 * </p>
 */
public interface TecnicoRepository extends JpaRepository<Tecnico, Integer> {

}
