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

/**
 * Serviço responsável pelas regras de negócio e operações relacionadas à entidade {@link Cliente}.
 *
 * <p>
 * Fornece métodos para criar, atualizar, buscar e excluir clientes,
 * garantindo validações de integridade como CPF e e-mail únicos,
 * além de criptografar senhas com {@link BCryptPasswordEncoder}.
 * </p>
 *
 * <p>Marcada com {@link Service} para que o Spring gerencie como um componente de serviço.</p>
 */
@Service
public class ClienteService {

    /** Repositório JPA para persistência e consultas de {@link Cliente}. */
    @Autowired
    private ClienteRepository repository;

    /** Repositório para consultas genéricas de {@link Pessoa}, usado em validações de CPF e e-mail. */
    @Autowired
    private PessoaRepository pessoaRepository;

    /** Encoder para criptografar senhas antes de salvá-las no banco de dados. */
    @Autowired
    private BCryptPasswordEncoder encoder;

    /**
     * Busca um cliente pelo seu identificador.
     *
     * @param id Identificador único do cliente.
     * @return O {@link Cliente} encontrado ou {@code null} se não existir.
     */
    public Cliente findById(Integer id) {
        Optional<Cliente> obj = repository.findById(id);
        return obj.orElse(null);
    }

    /**
     * Retorna todos os clientes cadastrados.
     *
     * @return Lista de {@link Cliente}.
     */
    public List<Cliente> findAll() {
        return repository.findAll();
    }

    /**
     * Cria um novo cliente no sistema.
     *
     * <p>
     * Antes de persistir:
     * <ul>
     *   <li>Define o ID como {@code null} para evitar atualizações acidentais.</li>
     *   <li>Criptografa a senha usando {@link BCryptPasswordEncoder}.</li>
     *   <li>Valida se CPF e e-mail já estão cadastrados.</li>
     * </ul>
     * </p>
     *
     * @param objDTO Dados do cliente a ser criado.
     * @return O {@link Cliente} salvo no banco.
     */
    public Cliente create(ClienteDTO objDTO) {
        objDTO.setId(null);
        objDTO.setSenha(encoder.encode(objDTO.getSenha()));
        validaPorCpfEEmail(objDTO);
        Cliente newObj = new Cliente(objDTO);
        return repository.save(newObj);
    }

    /**
     * Atualiza um cliente existente.
     *
     * <p>
     * Passos executados:
     * <ul>
     *   <li>Define o ID do DTO para o mesmo do cliente a ser atualizado.</li>
     *   <li>Criptografa a nova senha.</li>
     *   <li>Valida CPF e e-mail para evitar duplicidade.</li>
     *   <li>Persiste os dados atualizados.</li>
     * </ul>
     * </p>
     *
     * @param id     Identificador do cliente a ser atualizado.
     * @param objDto DTO com as novas informações.
     * @return {@link Cliente} já persistido com as alterações.
     */
    public Cliente update(Integer id, @Valid ClienteDTO objDto) {
        objDto.setId(id);
        Cliente oldObj = findById(id);
        if(!objDto.getSenha().equals(oldObj.getSenha())) {
            objDto.setSenha(encoder.encode(objDto.getSenha()));
        }
        validaPorCpfEEmail(objDto);
        oldObj = new Cliente(objDto);
        return repository.save(oldObj);
    }

    /**
     * Exclui um cliente, desde que não possua chamados associados.
     *
     * @param id Identificador do cliente a ser removido.
     * @throws DataIntegrityViolationException se o cliente possuir chamados abertos ou fechados.
     */
    public void delete(Integer id) {
        Cliente obj = findById(id);
        if (obj.getChamados().size() > 0) {
            throw new DataIntegrityViolationException(
                "Este Cliente possui chamados e não pode ser deletado");
        }
        repository.deleteById(id);
    }

    /**
     * Verifica se já existe um CPF ou e-mail cadastrado no sistema.
     *
     * @param objDTO DTO com CPF e e-mail a serem validados.
     * @throws DataIntegrityViolationException se CPF ou e-mail já estiverem registrados.
     */
    private void validaPorCpfEEmail(ClienteDTO objDTO) {
        Optional<Pessoa> obj = pessoaRepository.findByCpf(objDTO.getCpf());
        if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema!");
        }

        obj = pessoaRepository.findByEmail(objDTO.getEmail());
        if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }
    }
}
