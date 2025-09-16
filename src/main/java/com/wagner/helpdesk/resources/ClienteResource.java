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

@RestController //indica que a classe é um controlador rest
@RequestMapping(value = "/clientes") // indica que esta classe é um endpont e já indica o seu caminho de acesso na URL, ex: 'localhost:8080/clientes'
public class ClienteResource {

	@Autowired
	private ClienteService service; // considerando que a classe de serviço e os métodos já estão criados.
	
	@GetMapping(value = "/{id}") //estou informando que estou recebendo uma variável de path
	public ResponseEntity<ClienteDTO> findById(@PathVariable Integer id){
		
		Cliente obj = service.findById(id);
		
		return ResponseEntity.ok().body(new ClienteDTO(obj));
		
	}
	
	@GetMapping //aqui não passo value, pois estou dizendo que quando houver uma requisição para /Clientes sem mais nada no path deve vir uma lista com todos os Clientes
	public ResponseEntity<List<ClienteDTO>> findAll(){
		
		List<Cliente> list = service.findAll();
		
		List<ClienteDTO> listDTO = list.stream().map(obj -> new ClienteDTO(obj)).collect(Collectors.toList());
		
		return ResponseEntity.ok().body(listDTO);
		
	}
	
	@PreAuthorize("hasAnyRole('CLIENTE')")
	@PostMapping // é usado para enviar dados para um servidor para que ele os processe e os salve ou os crie.
	public ResponseEntity<ClienteDTO> create(@RequestBody ClienteDTO objDTO) {
		/*
		 * A anotação @RequestBody faz com que o Spring pegue os dados do corpo da
		 * requisição e os converta automaticamente em um objeto Java.
		 */

		Cliente newObj = service.create(objDTO);

		/*
		 * O propósito dessa linha é criar a URL para o novo recurso que acabou de ser
		 * criado e devolvê-la na resposta HTTP. Em APIs REST, é uma boa prática
		 * retornar o status 201 Created e incluir o cabeçalho Location com a URI do
		 * recurso recém-criado.
		 */
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newObj.getId()).toUri();

		return ResponseEntity.created(uri).build();

	}
	
	@PreAuthorize("hasAnyRole('CLIENTE')")
	@PutMapping(value = "/{id}") 
	public ResponseEntity<ClienteDTO> update(@PathVariable Integer id, @Valid @RequestBody ClienteDTO objDto) {

		Cliente obj = service.update(id, objDto);

		return ResponseEntity.ok().body(new ClienteDTO(obj));

	}
	
	@PreAuthorize("hasAnyRole('CLIENTE')")
	@DeleteMapping(value = "/{id}") // estou informando que estou recebendo uma variável de path
	public ResponseEntity<ClienteDTO> delete(@PathVariable Integer id) {

		service.delete(id);

		return ResponseEntity.noContent().build();

	}
	
	
}
