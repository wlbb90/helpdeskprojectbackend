package com.wagner.helpdesk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.dtos.ClienteDTO;
import com.wagner.helpdesk.repositories.ClienteRepository;

@Service
public class ClienteService {

	@Autowired
	private ClienteRepository repository; // como estende do JpaRepository já vão ter métodos quepoderemos utilizar
	
	public Cliente findById(Integer id) {
		
		Optional<Cliente> obj = repository.findById(id);
			
		return obj.orElse(null);
		
	}

	public List<Cliente> findAll() {
		return repository.findAll();
	}

	public Cliente create(ClienteDTO objDTO) {
		/*
		 * caso o id passado na requisição já exista ele vai atualizar ao invés de criar,
		 * por isso adicionamos essa linha, para garantir que isto não vai ocorrer.
		 */
		objDTO.setId(null);

		Cliente newObj = new Cliente(objDTO);
		return repository.save(newObj);
		
	}
	
}
