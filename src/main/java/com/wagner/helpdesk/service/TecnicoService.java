package com.wagner.helpdesk.service;

import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Pessoa;
import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.dtos.TecnicoDTO;
import com.wagner.helpdesk.repositories.PessoaRepository;
import com.wagner.helpdesk.repositories.TecnicoRepository;
import com.wagner.helpdesk.service.exceptions.DataIntegrityViolationException;
import com.wagner.helpdesk.service.exceptions.ObjectNotFoundException;

@Service
public class TecnicoService {

	@Autowired
	private TecnicoRepository repository; // como estende do JpaRepository já vão ter métodos quepoderemos utilizar
	
	@Autowired
	private PessoaRepository pessoaRepository;
	
	@Autowired
	private BCryptPasswordEncoder encoder;
	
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
		objDTO.setSenha(encoder.encode(objDTO.getSenha()));
		validaPorCpfEEmail(objDTO); // validação
		Tecnico newObj = new Tecnico(objDTO);
		return repository.save(newObj);
		
	}
	
	public Tecnico update(Integer id, @Valid TecnicoDTO objDto) {
		objDto.setId(null);
		objDto.setSenha(encoder.encode(objDto.getSenha()));
		Tecnico oldObj = findById(id);
		validaPorCpfEEmail(objDto);
		oldObj = new Tecnico(objDto);
		
		return repository.save(oldObj);
	}
	
	public void delete(Integer id) {

		Tecnico obj= findById(id);
		if(obj.getChamados().size()> 0) {
			throw new DataIntegrityViolationException("Este técnico possui chamados e não pode ser deletado");
		}
		
	
		repository.deleteById(id);
	}

	private void validaPorCpfEEmail(TecnicoDTO objDTO) {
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
