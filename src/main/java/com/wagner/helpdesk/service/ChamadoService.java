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

/**
 * Camada de serviço responsável pelas regras de negócio e manipulação
 * da entidade {@link Chamado}.
 *
 * <p>
 * Fornece métodos para criação, atualização, exclusão e busca de chamados,
 * além de conversão de {@link ChamadoDTO} em {@link Chamado}.
 * </p>
 *
 * <p>Esta classe é anotada com {@link Service}, permitindo ao Spring gerenciá-la
 * como um componente de serviço injetável em outros pontos da aplicação.</p>
 */
@Service
public class ChamadoService {

    /** Repositório JPA que oferece métodos prontos para persistência da entidade Chamado. */
    @Autowired
    private ChamadoRepository repository;

    /** Serviço que provê dados de {@link Tecnico}, usado para associar técnico ao chamado. */
    @Autowired
    private TecnicoService tecnicoService;

    /** Serviço que provê dados de {@link Cliente}, usado para associar cliente ao chamado. */
    @Autowired
    private ClienteService clienteService;

    /**
     * Busca um chamado pelo seu identificador.
     *
     * @param id Identificador único do chamado.
     * @return Objeto {@link Chamado} correspondente ou {@code null} se não encontrado.
     */
    public Chamado findById(Integer id) {
        Optional<Chamado> obj = repository.findById(id);
        return obj.orElse(null);
    }

    /**
     * Retorna todos os chamados cadastrados.
     *
     * @return Lista de objetos {@link Chamado}.
     */
    public List<Chamado> findAll() {
        return repository.findAll();
    }

    /**
     * Cria um novo chamado a partir de um DTO.
     *
     * @param objDTO Objeto de transferência de dados com as informações do chamado.
     * @return {@link Chamado} persistido no banco.
     */
    public Chamado create(ChamadoDTO objDTO) {
        return repository.save(newChamado(objDTO));
    }

    /**
     * Atualiza um chamado existente com os dados de um DTO.
     *
     * @param id     Identificador do chamado a ser atualizado.
     * @param objDto Objeto com os novos dados.
     * @return {@link Chamado} atualizado e salvo no banco.
     */
    public Chamado update(Integer id, @Valid ChamadoDTO objDto) {
        objDto.setId(id);

        Chamado oldObj = findById(id);
        if (oldObj == null) {
            return null;
        }
        oldObj = updateChamado(oldObj, objDto);

        return repository.save(oldObj);
    }

    /**
     * Exclui um chamado do sistema.
     *
     * @param id Identificador do chamado a ser removido.
     */
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    /**
     * Converte um {@link ChamadoDTO} em um objeto {@link Chamado} pronto para persistência.
     *
     * <p>
     * Este método resolve as associações com {@link Tecnico} e {@link Cliente},
     * além de ajustar datas e enums de prioridade e status.
     * </p>
     *
     * @param obj DTO contendo os dados do chamado.
     * @return Instância de {@link Chamado} preenchida.
     */
    private Chamado newChamado(ChamadoDTO obj) {
        // Localiza o técnico e cliente pelo ID informado no DTO.
        Tecnico tecnico = tecnicoService.findById(obj.getTecnico());
        Cliente cliente = clienteService.findById(obj.getCliente());

        Chamado chamado = new Chamado();

        // Se for atualização, preserva o ID existente.
        if (obj.getId() != null) {
            chamado.setId(obj.getId());
        }

        // Se o status for '2' (fechado), registra a data de fechamento.
        if (obj.getStatus().equals(2)) {
            chamado.setDataFechamento(LocalDate.now());
        }

        // Preenche os demais campos.
        chamado.setTecnico(tecnico);
        chamado.setCliente(cliente);
        chamado.setPrioridade(Prioridade.toEnum(obj.getPrioridade()));
        chamado.setStatus(Status.toEnum(obj.getStatus()));
        chamado.setTitulo(obj.getTitulo());
        chamado.setObservacoes(obj.getObservacoes());

        return chamado;
    }

    /**
     * Preenche/Atualiza as informações de um objeto {@link Chamado} com base em um {@link ChamadoDTO}.
     * Este método é usado tanto para criação (se chamado for novo) quanto para atualização.
     *
     * @param chamado O objeto Chamado a ser preenchido/atualizado.
     * @param obj DTO contendo os dados do chamado.
     * @return Instância de {@link Chamado} preenchida/atualizada.
     */
    private Chamado updateChamado(Chamado chamado, ChamadoDTO obj) {
        Tecnico tecnico = tecnicoService.findById(obj.getTecnico());
        Cliente cliente = clienteService.findById(obj.getCliente());


        if (obj.getStatus().equals(2) && chamado.getDataFechamento() == null) {
            chamado.setDataFechamento(LocalDate.now());
        }

        if (obj.getId() != null) {
            chamado.setId(obj.getId());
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
