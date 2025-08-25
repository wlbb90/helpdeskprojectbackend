package com.wagner.helpdesk.resources;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.dtos.ClienteDTO;
import com.wagner.helpdesk.domain.dtos.TecnicoDTO;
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
	
	@GetMapping //aqui não passo value, pois estou dizendo que quando houver uma requisição para /tecnicos sem mais nada no path deve vir uma lista com todos os tecnicos
	public ResponseEntity<List<ClienteDTO>> findAll(){
		
		List<Cliente> list = service.findAll();
		
		List<ClienteDTO> listDTO = list.stream().map(obj -> new ClienteDTO(obj)).collect(Collectors.toList());
		
		return ResponseEntity.ok().body(listDTO);
		
	}
	
}
