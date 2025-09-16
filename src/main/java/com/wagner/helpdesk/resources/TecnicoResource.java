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

import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.dtos.TecnicoDTO;
import com.wagner.helpdesk.service.TecnicoService;

/**
 * Controlador REST que gerencia as operações de CRUD para a entidade {@link Tecnico}.
 *
 * <p>Todos os endpoints são acessados a partir do caminho base <b>/tecnicos</b>.
 * As respostas retornam objetos do tipo {@link TecnicoDTO} para evitar expor a
 * entidade completa diretamente.</p>
 *
 * <p>Algumas operações exigem papéis específicos de usuário, como <b>ADMIN</b> ou
 * <b>TECNICO</b>, controlados por {@link PreAuthorize}.</p>
 */
@RestController // Define que esta classe responde a requisições REST retornando JSON por padrão.
@RequestMapping(value = "/tecnicos") // Caminho base da API: ex.: http://localhost:8080/tecnicos
public class TecnicoResource {

    /** Serviço que contém a lógica de negócios e o acesso ao repositório de técnicos. */
    @Autowired
    private TecnicoService service;

    /**
     * Busca um técnico específico pelo seu identificador único.
     *
     * @param id Identificador do técnico informado no caminho da URL.
     * @return {@link ResponseEntity} contendo um {@link TecnicoDTO} se encontrado
     *         ou status 404 caso não exista.
     */
    @GetMapping(value = "/{id}") // GET /tecnicos/{id}
    public ResponseEntity<TecnicoDTO> findById(@PathVariable Integer id) {
        Tecnico obj = service.findById(id);
        return ResponseEntity.ok().body(new TecnicoDTO(obj));
    }

    /**
     * Retorna uma lista de todos os técnicos cadastrados no sistema.
     *
     * @return {@link ResponseEntity} com uma lista de {@link TecnicoDTO}.
     */
    @GetMapping // GET /tecnicos
    public ResponseEntity<List<TecnicoDTO>> findAll() {
        List<Tecnico> list = service.findAll();

        // Converte cada entidade em um DTO para não expor a estrutura completa do domínio.
        List<TecnicoDTO> listDTO = list.stream()
                                       .map(obj -> new TecnicoDTO(obj))
                                       .collect(Collectors.toList());

        return ResponseEntity.ok().body(listDTO);
    }

    /**
     * Cria um novo técnico.
     *
     * <p>Somente usuários com papel ADMIN ou TECNICO podem acessar este recurso.</p>
     *
     * @param objDTO Dados do novo técnico enviados em JSON no corpo da requisição.
     * @return {@link ResponseEntity} com status 201 Created e cabeçalho Location
     *         apontando para a URI do recurso recém-criado.
     */
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @PostMapping // POST /tecnicos
    public ResponseEntity<TecnicoDTO> create(@Valid @RequestBody TecnicoDTO objDTO) {
        /*
         * @RequestBody converte automaticamente o JSON recebido em um objeto TecnicoDTO.
         * @Valid garante a validação dos campos conforme anotações de validação do DTO.
         */
        Tecnico newObj = service.create(objDTO);

        /*
         * Constrói a URI do recurso criado (ex.: /tecnicos/{idGerado}) e a inclui no cabeçalho Location.
         * Prática REST: retornar 201 Created + Location.
         */
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                             .path("/{id}")
                                             .buildAndExpand(newObj.getId())
                                             .toUri();

        return ResponseEntity.created(uri).build();
    }

    /**
     * Atualiza os dados de um técnico existente.
     *
     * <p>Somente usuários com papel ADMIN ou TECNICO podem acessar este recurso.</p>
     *
     * @param id     Identificador do técnico a ser atualizado (informado na URL).
     * @param objDto Objeto contendo os novos dados para atualização.
     * @return {@link ResponseEntity} com o {@link TecnicoDTO} atualizado.
     */
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @PutMapping(value = "/{id}") // PUT /tecnicos/{id}
    public ResponseEntity<TecnicoDTO> update(@PathVariable Integer id,
                                             @Valid @RequestBody TecnicoDTO objDto) {
        Tecnico obj = service.update(id, objDto);
        return ResponseEntity.ok().body(new TecnicoDTO(obj));
    }

    /**
     * Remove um técnico do sistema.
     *
     * <p>Somente usuários com papel ADMIN ou TECNICO podem acessar este recurso.</p>
     *
     * @param id Identificador do técnico a ser excluído.
     * @return {@link ResponseEntity} com status 204 No Content se a exclusão for bem-sucedida.
     */
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    @DeleteMapping(value = "/{id}") // DELETE /tecnicos/{id}
    public ResponseEntity<TecnicoDTO> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
