package com.wagner.helpdesk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Chamado;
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
	
	
	
}
