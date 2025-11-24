package com.wagner.helpdesk.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.wagner.helpdesk.domain.Chamado;
import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.enums.Perfil;
import com.wagner.helpdesk.domain.enums.Prioridade;
import com.wagner.helpdesk.domain.enums.Status;
import com.wagner.helpdesk.repositories.ChamadoRepository;
import com.wagner.helpdesk.repositories.ClienteRepository;
import com.wagner.helpdesk.repositories.TecnicoRepository;

/**
 * Serviço responsável por popular o banco de dados inicial com registros de teste.
 *
 * <p>
 * Cria instâncias de {@link Tecnico}, {@link Cliente} e {@link Chamado} e persiste
 * usando os repositórios correspondentes. Também adiciona perfis de acesso e
 * criptografa senhas com {@link BCryptPasswordEncoder}.
 * </p>
 */
@Service
public class DBService {

    /** Repositório para persistência de técnicos. */
    @Autowired
    private TecnicoRepository tecnicoRepository;

    /** Repositório para persistência de clientes. */
    @Autowired
    private ClienteRepository clienteRepository;

    /** Repositório para persistência de chamados. */
    @Autowired
    private ChamadoRepository chamadoRepository;

    /** Encoder para criptografar senhas antes de salvar usuários. */
    @Autowired
    private BCryptPasswordEncoder encoder;

    /**
     * Método que instancia o banco de dados com dados iniciais.
     *
     * <p>
     * Cria:
     * <ul>
     *   <li>Um técnico com perfil ADMIN</li>
     *   <li>Um cliente</li>
     *   <li>Um chamado associado ao técnico e cliente criados</li>
     * </ul>
     * Persiste todos os objetos nos respectivos repositórios.
     * </p>
     */
    public void instaciaDB() {

        // Criação de um técnico com senha criptografada e perfil ADMIN
        Tecnico tec1 = new Tecnico(
            null, 
            "Wagner Braga",
            "76045777093", 
            "wagner@mail.com",
            encoder.encode("123")
        );
        tec1.addPerfil(Perfil.ADMIN);

        // Criação de um cliente com senha criptografada
        Cliente cli1 = new Cliente(
            null, 
            "Linus Torvalds", 
            "70511744013", 
            "linus@mail.com", 
            encoder.encode("123")
        );

        // Criação de um chamado associado ao técnico e cliente
        Chamado cha1 = new Chamado(
            null, 
            Prioridade.MEDIA, 
            Status.ANDAMENTO,  
            "Chamado 01", 
            "primeiro chamado", 
            tec1, 
            cli1
        );

        // Persistência das entidades nos respectivos repositórios
        tecnicoRepository.saveAll(Arrays.asList(tec1));
        clienteRepository.saveAll(Arrays.asList(cli1));
        chamadoRepository.saveAll(Arrays.asList(cha1));
    }
}
