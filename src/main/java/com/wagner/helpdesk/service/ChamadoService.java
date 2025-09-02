package com.wagner.helpdesk.service;

import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Chamado;
import com.wagner.helpdesk.domain.dtos.ChamadoDTO;
import com.wagner.helpdesk.repositories.ChamadoRepository;

@Service
public class ChamadoService {

	@Autowired
	private ChamadoRepository repository; // como estende do JpaRepository já vão ter métodos quepoderemos utilizar
	
	public Chamado findById(Integer id) {
		
		Optional<Chamado> obj = repository.findById(id);
			
		return obj.orElse(null);
		
	}

	public List<Chamado> findAll() {
		return repository.findAll();
	}


	public Chamado create(ChamadoDTO objDTO) {
		/*
		 * caso o id passado na requisição já exista ele vai atualizar ao invés de criar,
		 * por isso adicionamos essa linha, para garantir que isto não vai ocorrer.
		 */
		objDTO.setId(null);
		Chamado newObj = new Chamado(objDTO);
		return repository.save(newObj);
		
	}
	
	public Chamado update(Integer id, @Valid ChamadoDTO objDto) {
		objDto.setId(null);
		Chamado oldObj = findById(id);
		oldObj = new Chamado(objDto);
		
		return repository.save(oldObj);
	}
	
	public void delete(Integer id) {
		
		repository.deleteById(id);
	}

	
	
	
}
