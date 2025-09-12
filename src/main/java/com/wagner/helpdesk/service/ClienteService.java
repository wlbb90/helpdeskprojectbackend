package com.wagner.helpdesk.service;

import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.Pessoa;
import com.wagner.helpdesk.domain.dtos.ClienteDTO;
import com.wagner.helpdesk.repositories.ClienteRepository;
import com.wagner.helpdesk.repositories.PessoaRepository;
import com.wagner.helpdesk.service.exceptions.DataIntegrityViolationException;

@Service
public class ClienteService {

	@Autowired
	private ClienteRepository repository; // como estende do JpaRepository já vão ter métodos quepoderemos utilizar
	
	@Autowired
	private PessoaRepository pessoaRepository;
	
	@Autowired
	private BCryptPasswordEncoder encoder;
	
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
		objDTO.setSenha(encoder.encode(objDTO.getSenha()));
		validaPorCpfEEmail(objDTO);
		Cliente newObj = new Cliente(objDTO);
		return repository.save(newObj);
		
	}
	
	public Cliente update(Integer id, @Valid ClienteDTO objDto) {
		objDto.setId(null);
		objDto.setSenha(encoder.encode(objDto.getSenha()));
		Cliente oldObj = findById(id);
		validaPorCpfEEmail(objDto);
		oldObj = new Cliente(objDto);
		
		return repository.save(oldObj);
	}
	
	public void delete(Integer id) {

		Cliente obj= findById(id);
		if(obj.getChamados().size()> 0) {
			throw new DataIntegrityViolationException("Este Cliente possui chamados e não pode ser deletado");
		}
		
	
		repository.deleteById(id);
	}
	
	private void validaPorCpfEEmail(ClienteDTO objDTO) {
		Optional<Pessoa> obj = pessoaRepository.findByCpf(objDTO.getCpf());
		if(obj.isPresent() && obj.get().getId() != objDTO.getId()) {
			throw new DataIntegrityViolationException("CPF já cadastrado no sistema!");
		}
		
		obj = pessoaRepository.findByEmail(objDTO.getEmail());
		if(obj.isPresent() && obj.get().getId() != objDTO.getId()) {
			throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
		}
	}
	
}
