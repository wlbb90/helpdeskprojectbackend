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

@RestController // indica que a classe é um controlador rest
@RequestMapping(value = "/tecnicos") // indica que esta classe é um endpont e já indica o seu caminho de acesso na
										// URL, ex: 'localhost:8080/tecnicos'
public class TecnicoResource {

	@Autowired
	private TecnicoService service; // considerando que a classe de serviço e os métodos já estão criados.

	@GetMapping(value = "/{id}") // estou informando que estou recebendo uma variável de path
	public ResponseEntity<TecnicoDTO> findById(@PathVariable Integer id) {

		Tecnico obj = service.findById(id);

		return ResponseEntity.ok().body(new TecnicoDTO(obj));

	}

	@GetMapping // aqui não passo value, pois estou dizendo que quando houver uma requisição
				// para /tecnicos sem mais nada no path deve vir uma lista com todos os tecnicos
	public ResponseEntity<List<TecnicoDTO>> findAll() {

		List<Tecnico> list = service.findAll();

		List<TecnicoDTO> listDTO = list.stream().map(obj -> new TecnicoDTO(obj)).collect(Collectors.toList());

		return ResponseEntity.ok().body(listDTO);

	}
	@PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
	@PostMapping // é usado para enviar dados para um servidor para que ele os processe e os salve ou os crie.
	public ResponseEntity<TecnicoDTO> create(@Valid @RequestBody TecnicoDTO objDTO) {
		/*
		 * A anotação @RequestBody faz com que o Spring pegue os dados do corpo da
		 * requisição e os converta automaticamente em um objeto Java.
		 */

		Tecnico newObj = service.create(objDTO);

		/*
		 * O propósito dessa linha é criar a URL para o novo recurso que acabou de ser
		 * criado e devolvê-la na resposta HTTP. Em APIs REST, é uma boa prática
		 * retornar o status 201 Created e incluir o cabeçalho Location com a URI do
		 * recurso recém-criado.
		 */
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newObj.getId()).toUri();

		return ResponseEntity.created(uri).build();

	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
	@PutMapping(value = "/{id}") 
	public ResponseEntity<TecnicoDTO> update(@PathVariable Integer id, @Valid @RequestBody TecnicoDTO objDto) {

		Tecnico obj = service.update(id, objDto);

		return ResponseEntity.ok().body(new TecnicoDTO(obj));

	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
	@DeleteMapping(value = "/{id}") // estou informando que estou recebendo uma variável de path
	public ResponseEntity<TecnicoDTO> delete(@PathVariable Integer id) {

		service.delete(id);

		return ResponseEntity.noContent().build();

	}

}
