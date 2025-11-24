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

/**
 * Serviço responsável pelas regras de negócio e operações da entidade {@link Tecnico}.
 *
 * <p>
 * Possui métodos para criar, atualizar, buscar e excluir técnicos, garantindo:
 * <ul>
 *   <li>Validação de CPF e e-mail únicos.</li>
 *   <li>Criptografia de senhas com {@link BCryptPasswordEncoder}.</li>
 *   <li>Bloqueio de exclusão caso existam chamados vinculados.</li>
 * </ul>
 * </p>
 *
 * <p>Marcada com {@link Service} para que o Spring gerencie como um componente de serviço.</p>
 */
@Service
public class TecnicoService {

    /** Repositório JPA para persistência e consultas de {@link Tecnico}. */
    @Autowired
    private TecnicoRepository repository;

    /** Repositório para consultas genéricas de {@link Pessoa}, usado na validação de CPF e e-mail. */
    @Autowired
    private PessoaRepository pessoaRepository;

    /** Encoder para criptografar senhas antes de salvá-las no banco de dados. */
    @Autowired
    private BCryptPasswordEncoder encoder;

    /**
     * Busca um técnico pelo seu identificador.
     *
     * @param id Identificador único do técnico.
     * @return O {@link Tecnico} encontrado.
     * @throws ObjectNotFoundException caso o técnico não seja encontrado.
     */
    public Tecnico findById(Integer id) {
        Optional<Tecnico> obj = repository.findById(id);
        return obj.orElseThrow(() ->
            new ObjectNotFoundException("Objeto não encontrado! id: " + id)
        );
    }

    /**
     * Retorna todos os técnicos cadastrados.
     *
     * @return Lista de {@link Tecnico}.
     */
    public List<Tecnico> findAll() {
        return repository.findAll();
    }

    /**
     * Cria um novo técnico no sistema.
     *
     * <p>
     * Passos executados:
     * <ul>
     *   <li>Define o ID como {@code null} para evitar atualização acidental.</li>
     *   <li>Criptografa a senha usando {@link BCryptPasswordEncoder}.</li>
     *   <li>Valida CPF e e-mail para garantir unicidade.</li>
     * </ul>
     * </p>
     *
     * @param objDTO Dados do técnico a ser criado.
     * @return O {@link Tecnico} salvo no banco de dados.
     */
    public Tecnico create(TecnicoDTO objDTO) {
        objDTO.setId(null);
        objDTO.setSenha(encoder.encode(objDTO.getSenha()));
        validaPorCpfEEmail(objDTO);
        Tecnico newObj = new Tecnico(objDTO);
        return repository.save(newObj);
    }

    /**
     * Atualiza os dados de um técnico existente.
     *
     * <p>
     * Processos realizados:
     * <ul>
     *   <li>Atribui o ID recebido ao DTO para identificar o registro.</li>
     *   <li>Criptografa a nova senha.</li>
     *   <li>Valida CPF e e-mail para evitar duplicidades.</li>
     * </ul>
     * </p>
     *
     * @param id     Identificador do técnico a ser atualizado.
     * @param objDto DTO com os novos dados.
     * @return {@link Tecnico} atualizado e persistido.
     */
    public Tecnico update(Integer id, @Valid TecnicoDTO objDto) {
        objDto.setId(id);
        Tecnico oldObj = findById(id);
        if(!objDto.getSenha().equals(oldObj.getSenha())) {
            objDto.setSenha(encoder.encode(objDto.getSenha()));
        }
        validaPorCpfEEmail(objDto);
        oldObj = new Tecnico(objDto);
        return repository.save(oldObj);
    }

    /**
     * Exclui um técnico do sistema.
     *
     * @param id Identificador do técnico a ser removido.
     * @throws DataIntegrityViolationException se o técnico possuir chamados associados.
     */
    public void delete(Integer id) {
        Tecnico obj = findById(id);
        if (obj.getChamados().size() > 0) {
            throw new DataIntegrityViolationException(
                "Este técnico possui chamados e não pode ser deletado"
            );
        }
        repository.deleteById(id);
    }

    /**
     * Valida se o CPF e o e-mail informados já estão cadastrados no sistema.
     *
     * @param objDTO DTO com os dados de CPF e e-mail a serem verificados.
     * @throws DataIntegrityViolationException se CPF ou e-mail já estiverem registrados em outro usuário.
     */
    private void validaPorCpfEEmail(TecnicoDTO objDTO) {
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
