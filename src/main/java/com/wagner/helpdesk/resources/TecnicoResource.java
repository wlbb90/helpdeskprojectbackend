package com.wagner.helpdesk.resources;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.dtos.TecnicoDTO;
import com.wagner.helpdesk.service.TecnicoService;

@RestController //indica que a classe é um controlador rest
@RequestMapping(value = "/tecnicos") // indica que esta classe é um endpont e já indica o seu caminho de acesso na URL, ex: 'localhost:8080/tecnicos'
public class TecnicoResource {

	@Autowired
	private TecnicoService service; // considerando que a classe de serviço e os métodos já estão criados.
	
	@GetMapping(value = "/{id}") //estou informando que estou recebendo uma variável de path
	public ResponseEntity<TecnicoDTO> findById(@PathVariable Integer id){
		
		Tecnico obj = service.findById(id);
		
		return ResponseEntity.ok().body(new TecnicoDTO(obj));
		
	}
	
	@GetMapping //aqui não passo value, pois estou dizendo que quando houver uma requisição para /tecnicos sem mais nada no path deve vir uma lista com todos os tecnicos
	public ResponseEntity<List<TecnicoDTO>> findAll(){
		
		List<Tecnico> list = service.findAll();
		
		List<TecnicoDTO> listDTO = list.stream().map(obj -> new TecnicoDTO(obj)).collect(Collectors.toList());
		
		return ResponseEntity.ok().body(listDTO);
		
	}
	
	
}
