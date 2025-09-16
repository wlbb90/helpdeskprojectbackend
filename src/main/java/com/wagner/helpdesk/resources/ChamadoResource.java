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
import com.wagner.helpdesk.domain.Chamado;
import com.wagner.helpdesk.domain.dtos.ChamadoDTO;
import com.wagner.helpdesk.domain.dtos.ChamadoDTO;
import com.wagner.helpdesk.service.ChamadoService;

@RestController //indica que a classe é um controlador rest
@RequestMapping(value = "/chamados") // indica que esta classe é um endpont e já indica o seu caminho de acesso na URL, ex: 'localhost:8080/Chamados'
public class ChamadoResource {

	@Autowired
	private ChamadoService service; // considerando que a classe de serviço e os métodos já estão criados.
	
	@GetMapping(value = "/{id}") //estou informando que estou recebendo uma variável de path
	public ResponseEntity<ChamadoDTO> findById(@PathVariable Integer id){
		
		Chamado obj = service.findById(id);
		
		return ResponseEntity.ok().body(new ChamadoDTO(obj));
		
	}
	
	@GetMapping //aqui não passo value, pois estou dizendo que quando houver uma requisição para /Chamados sem mais nada no path deve vir uma lista com todos os Chamados
	public ResponseEntity<List<ChamadoDTO>> findAll(){
		
		List<Chamado> list = service.findAll();
		
		List<ChamadoDTO> listDTO = list.stream().map(obj -> new ChamadoDTO(obj)).collect(Collectors.toList());
		
		return ResponseEntity.ok().body(listDTO);
		
	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
	@PostMapping // é usado para enviar dados para um servidor para que ele os processe e os salve ou os crie.
	public ResponseEntity<ChamadoDTO> create(@RequestBody @Valid ChamadoDTO objDTO) {
		/*
		 * A anotação @RequestBody faz com que o Spring pegue os dados do corpo da
		 * requisição e os converta automaticamente em um objeto Java.
		 */

		Chamado newObj = service.create(objDTO);

		/*
		 * O propósito dessa linha é criar a URL para o novo recurso que acabou de ser
		 * criado e devolvê-la na resposta HTTP. Em APIs REST, é uma boa prática
		 * retornar o status 201 Created e incluir o cabeçalho Location com a URI do
		 * recurso recém-criado.
		 */
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newObj.getId()).toUri();

		return ResponseEntity.created(uri).build();

	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
	@PutMapping(value = "/{id}") 
	public ResponseEntity<ChamadoDTO> update(@PathVariable Integer id, @Valid @RequestBody ChamadoDTO objDto) {

		Chamado obj = service.update(id, objDto);

		return ResponseEntity.ok().body(new ChamadoDTO(obj));

	}
	
	@PreAuthorize("hasAnyRole('ADMIN', 'CLIENTE')")
	@DeleteMapping(value = "/{id}") // estou informando que estou recebendo uma variável de path
	public ResponseEntity<ChamadoDTO> delete(@PathVariable Integer id) {

		service.delete(id);

		return ResponseEntity.noContent().build();

	}
	
}
