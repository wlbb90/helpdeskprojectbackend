package com.wagner.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wagner.helpdesk.domain.Chamado;

/**
 * Repositório para a entidade {@link Chamado}.
 *
 * <p>
 * Estende {@link JpaRepository}, fornecendo métodos padrão para operações CRUD:
 * salvar, buscar por ID, listar todos, deletar, entre outros.
 * </p>
 *
 * <p>
 * O parâmetro {@code Chamado} indica o tipo da entidade, e {@code Integer} indica o tipo do ID.
 * </p>
 *
 * <p>
 * Consultas personalizadas podem ser adicionadas aqui, caso seja necessário filtrar chamados
 * por cliente, técnico ou status, utilizando a sintaxe de query do Spring Data JPA.
 * </p>
 */
public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {

}
