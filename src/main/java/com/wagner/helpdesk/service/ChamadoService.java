package com.wagner.helpdesk.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Chamado;
import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.dtos.ChamadoDTO;
import com.wagner.helpdesk.domain.enums.Prioridade;
import com.wagner.helpdesk.domain.enums.Status;
import com.wagner.helpdesk.repositories.ChamadoRepository;

@Service
public class ChamadoService {

	@Autowired
	private ChamadoRepository repository; // como estende do JpaRepository já vão ter métodos quepoderemos utilizar
	
	@Autowired
	private TecnicoService tecnicoService;
	
	@Autowired
	private ClienteService clienteService;
	
	public Chamado findById(Integer id) {
		
		Optional<Chamado> obj = repository.findById(id);
			
		return obj.orElse(null);
		
	}

	public List<Chamado> findAll() {
		return repository.findAll();
	}


	public Chamado create(ChamadoDTO objDTO) {

		return repository.save(newChamado(objDTO));
		
	}
	

	
	public Chamado update(Integer id, @Valid ChamadoDTO objDto) {
		objDto.setId(null);
		Chamado oldObj = findById(id);
		oldObj = newChamado(objDto);
		
		return repository.save(oldObj);
	}
	
//	public void delete(Integer id) {
//		
//		repository.deleteById(id);
//	}

	
	private Chamado newChamado(ChamadoDTO obj) {
		Tecnico tecnico = tecnicoService.findById(obj.getTecnico());
		Cliente cliente = clienteService.findById(obj.getCliente());		
		Chamado chamado = new Chamado();
		if(obj.getId() != null) {
			chamado.setId(obj.getId());
		}
		
		if(obj.getStatus().equals(2)) {
			chamado.setDataFechamento(LocalDate.now());
		}
		chamado.setTecnico(tecnico);
		chamado.setCliente(cliente);
		chamado.setPrioridade(Prioridade.toEnum(obj.getPrioridade()));
		chamado.setStatus(Status.toEnum(obj.getStatus()));
		chamado.setTitulo(obj.getTitulo());
		chamado.setObservacoes(obj.getObservacoes());
		
		return chamado;
		
	}
	
}
