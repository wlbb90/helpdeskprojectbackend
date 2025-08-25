package com.wagner.helpdesk.resources;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wagner.helpdesk.domain.Chamado;
import com.wagner.helpdesk.domain.dtos.ChamadoDTO;
import com.wagner.helpdesk.service.ChamadoService;

@RestController //indica que a classe é um controlador rest
@RequestMapping(value = "/chamados") // indica que esta classe é um endpont e já indica o seu caminho de acesso na URL, ex: 'localhost:8080/clientes'
public class ChamadoResource {

	@Autowired
	private ChamadoService service; // considerando que a classe de serviço e os métodos já estão criados.
	
	@GetMapping(value = "/{id}") //estou informando que estou recebendo uma variável de path
	public ResponseEntity<ChamadoDTO> findById(@PathVariable Integer id){
		
		Chamado obj = service.findById(id);
		
		return ResponseEntity.ok().body(new ChamadoDTO(obj));
		
	}
	
	@GetMapping //aqui não passo value, pois estou dizendo que quando houver uma requisição para /tecnicos sem mais nada no path deve vir uma lista com todos os tecnicos
	public ResponseEntity<List<ChamadoDTO>> findAll(){
		
		List<Chamado> list = service.findAll();
		
		List<ChamadoDTO> listDTO = list.stream().map(obj -> new ChamadoDTO(obj)).collect(Collectors.toList());
		
		return ResponseEntity.ok().body(listDTO);
		
	}
	
}
