package com.wagner.helpdesk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.dtos.TecnicoDTO;
import com.wagner.helpdesk.repositories.TecnicoRepository;
import com.wagner.helpdesk.service.exceptions.ObjectNotFoundException;

@Service
public class TecnicoService {

	@Autowired
	private TecnicoRepository repository; // como estende do JpaRepository já vão ter métodos quepoderemos utilizar
	
	public Tecnico findById(Integer id) {
		
		Optional<Tecnico> obj = repository.findById(id);
			
		return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! id: "+ id));
		
	}

	public List<Tecnico> findAll() {
		return repository.findAll();
	}

	public Tecnico create(TecnicoDTO objDTO) {
		/*
		 * caso o id passado na requisição já exista ele vai atualizar ao invés de criar,
		 * por isso adicionamos essa linha, para garantir que isto não vai ocorrer.
		 */
		objDTO.setId(null);

		Tecnico newObj = new Tecnico(objDTO);
		return repository.save(newObj);
		
	}
	
}
