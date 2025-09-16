package com.wagner.helpdesk.resources;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.wagner.helpdesk.domain.Chamado;
import com.wagner.helpdesk.domain.dtos.ChamadoDTO;
import com.wagner.helpdesk.service.ChamadoService;

/**
 * Controlador REST responsável por gerenciar os recursos de {@link Chamado}.
 * 
 * <p>Esta classe expõe endpoints HTTP para criar, buscar, atualizar e excluir
 * chamados. Ela utiliza o serviço {@link ChamadoService} para a lógica de
 * negócios e conversão de entidades para DTOs.</p>
 *
 * <p>Todos os endpoints estão mapeados sob o caminho base <b>/chamados</b>.</p>
 */
@RestController // Define que esta classe é um controlador REST, retornando dados em JSON.
@RequestMapping(value = "/chamados") // Define a raiz do endpoint: ex.: http://localhost:8080/chamados
public class ChamadoResource {

    /** Serviço responsável pela lógica de negócios e acesso a dados de Chamados. */
    @Autowired
    private ChamadoService service;

    /**
     * Busca um chamado específico pelo seu identificador.
     *
     * @param id Identificador único do chamado (obtido da URL).
     * @return {@link ResponseEntity} contendo um {@link ChamadoDTO} do chamado encontrado
     *         ou um erro 404 caso não exista.
     */
    @GetMapping(value = "/{id}") // Mapeia requisições GET com um ID no caminho, ex.: /chamados/1
    public ResponseEntity<ChamadoDTO> findById(@PathVariable Integer id) {
        // Busca a entidade Chamado pelo ID
        Chamado obj = service.findById(id);

        // Converte para DTO e retorna 200 OK
        return ResponseEntity.ok().body(new ChamadoDTO(obj));
    }

    /**
     * Retorna uma lista com todos os chamados cadastrados.
     *
     * @return {@link ResponseEntity} contendo uma lista de {@link ChamadoDTO}.
     */
    @GetMapping // GET em /chamados sem parâmetros retorna todos os registros
    public ResponseEntity<List<ChamadoDTO>> findAll() {
        // Obtém todas as entidades Chamado
        List<Chamado> list = service.findAll();

        // Converte cada Chamado em ChamadoDTO
        List<ChamadoDTO> listDTO =
            list.stream().map(obj -> new ChamadoDTO(obj)).collect(Collectors.toList());

        // Retorna a lista com status 200 OK
        return ResponseEntity.ok().body(listDTO);
    }

    /**
     * Cria um novo chamado.
     *
     * <p>Somente usuários com papéis ADMIN ou CLIENTE podem acessar.</p>
     *
     * @param objDTO Dados do chamado enviados no corpo da requisição em JSON.
     * @return {@link ResponseEntity} com código 201 Created e cabeçalho Location
     *         apontando para a URI do recurso criado.
     */
    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')") // Permite apenas usuários com ROLE_ADMIN ou ROLE_CLIENTE
    @PostMapping // Recebe requisições POST em /chamados
    public ResponseEntity<ChamadoDTO> create(@RequestBody @Valid ChamadoDTO objDTO) {
        /*
         * @RequestBody: indica que os dados JSON do corpo da requisição
         * serão convertidos automaticamente em um objeto ChamadoDTO.
         * @Valid: aciona a validação Bean Validation (javax.validation).
         */
        Chamado newObj = service.create(objDTO);

        /*
         * Cria a URI para o novo recurso, seguindo a boa prática REST de
         * retornar no cabeçalho Location a URL do recurso recém-criado.
         */
        URI uri = ServletUriComponentsBuilder
                    .fromCurrentRequest()     // pega a URL atual (/chamados)
                    .path("/{id}")            // acrescenta /{id}
                    .buildAndExpand(newObj.getId()) // substitui {id} pelo ID real
                    .toUri();

        // Retorna 201 Created com o cabeçalho Location apontando para a nova URI
        return ResponseEntity.created(uri).build();
    }

    /**
     * Atualiza os dados de um chamado existente.
     *
     * <p>Somente usuários com papéis ADMIN ou CLIENTE podem acessar.</p>
     *
     * @param id     Identificador do chamado a ser atualizado.
     * @param objDto Dados atualizados enviados no corpo da requisição.
     * @return {@link ResponseEntity} contendo o {@link ChamadoDTO} já atualizado.
     */
    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
    @PutMapping(value = "/{id}") // PUT em /chamados/{id} para atualizar o recurso
    public ResponseEntity<ChamadoDTO> update(@PathVariable Integer id,
                                             @Valid @RequestBody ChamadoDTO objDto) {
        Chamado obj = service.update(id, objDto);
        return ResponseEntity.ok().body(new ChamadoDTO(obj));
    }

    /**
     * Exclui um chamado pelo seu identificador.
     *
     * <p>Somente usuários com papéis ADMIN ou CLIENTE podem acessar.</p>
     *
     * @param id Identificador do chamado a ser removido.
     * @return {@link ResponseEntity} com status 204 No Content se a exclusão for bem-sucedida.
     */
    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
    @DeleteMapping(value = "/{id}") // DELETE em /chamados/{id}
    public ResponseEntity<ChamadoDTO> delete(@PathVariable Integer id) {
        service.delete(id);
        // Retorna 204 No Content indicando que o recurso foi excluído
        return ResponseEntity.noContent().build();
    }

}
