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

import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.dtos.ClienteDTO;
import com.wagner.helpdesk.service.ClienteService;

/**
 * Controlador REST responsável pelas operações de CRUD para {@link Cliente}.
 *
 * <p>Todos os endpoints são expostos a partir do caminho base <b>/clientes</b>.
 * Os métodos convertem entidades em {@link ClienteDTO} para garantir que apenas
 * os dados necessários sejam enviados ao cliente da API.</p>
 *
 * <p>Alguns endpoints exigem que o usuário tenha o papel <b>CLIENTE</b>, 
 * conforme indicado nas anotações {@link PreAuthorize}.</p>
 */
@RestController // Indica que esta classe lida com requisições REST e retorna JSON por padrão.
@RequestMapping(value = "/clientes") // Define o caminho base: ex.: http://localhost:8080/clientes
public class ClienteResource {

    /** Serviço que contém a lógica de negócios e acesso a dados de Cliente. */
    @Autowired
    private ClienteService service;

    /**
     * Busca um cliente pelo identificador único.
     *
     * @param id ID do cliente (extraído do caminho da URL).
     * @return {@link ResponseEntity} contendo um {@link ClienteDTO} com os dados do cliente
     *         ou status 404 caso não seja encontrado.
     */
    @GetMapping(value = "/{id}") // GET /clientes/{id}
    public ResponseEntity<ClienteDTO> findById(@PathVariable Integer id) {
        Cliente obj = service.findById(id);
        return ResponseEntity.ok().body(new ClienteDTO(obj));
    }

    /**
     * Retorna todos os clientes cadastrados.
     *
     * @return {@link ResponseEntity} contendo uma lista de {@link ClienteDTO}.
     */
    @GetMapping // GET /clientes
    public ResponseEntity<List<ClienteDTO>> findAll() {
        List<Cliente> list = service.findAll();

        // Converte a lista de entidades em lista de DTOs para evitar expor a entidade completa
        List<ClienteDTO> listDTO = list.stream()
                                       .map(obj -> new ClienteDTO(obj))
                                       .collect(Collectors.toList());

        return ResponseEntity.ok().body(listDTO);
    }

    /**
     * Cria um novo cliente.
     *
     * <p>Somente usuários com papel CLIENTE podem acessar este endpoint.</p>
     *
     * @param objDTO Dados do cliente enviados no corpo da requisição (JSON).
     * @return {@link ResponseEntity} com status 201 Created e cabeçalho Location
     *         apontando para a URI do recurso recém-criado.
     */
    @PreAuthorize("hasAnyRole('CLIENTE')")
    @PostMapping // POST /clientes
    public ResponseEntity<ClienteDTO> create(@RequestBody ClienteDTO objDTO) {
        /*
         * @RequestBody converte automaticamente o JSON recebido em um objeto ClienteDTO.
         */
        Cliente newObj = service.create(objDTO);

        /*
         * Cria a URI do recurso criado: /clientes/{idGerado}
         * Boa prática REST: devolver 201 Created + Location no cabeçalho.
         */
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                             .path("/{id}")
                                             .buildAndExpand(newObj.getId())
                                             .toUri();

        return ResponseEntity.created(uri).build();
    }

    /**
     * Atualiza os dados de um cliente existente.
     *
     * <p>Somente usuários com papel CLIENTE podem acessar este endpoint.</p>
     *
     * @param id     Identificador do cliente a ser atualizado (URL).
     * @param objDto Dados atualizados do cliente.
     * @return {@link ResponseEntity} contendo o {@link ClienteDTO} com os novos dados.
     */
    @PreAuthorize("hasAnyRole('CLIENTE')")
    @PutMapping(value = "/{id}") // PUT /clientes/{id}
    public ResponseEntity<ClienteDTO> update(@PathVariable Integer id,
                                             @Valid @RequestBody ClienteDTO objDto) {
        Cliente obj = service.update(id, objDto);
        return ResponseEntity.ok().body(new ClienteDTO(obj));
    }

    /**
     * Exclui um cliente com base no identificador informado.
     *
     * <p>Somente usuários com papel CLIENTE podem acessar este endpoint.</p>
     *
     * @param id Identificador do cliente a ser removido.
     * @return {@link ResponseEntity} com status 204 No Content se a exclusão for bem-sucedida.
     */
    @PreAuthorize("hasAnyRole('CLIENTE')")
    @DeleteMapping(value = "/{id}") // DELETE /clientes/{id}
    public ResponseEntity<ClienteDTO> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
