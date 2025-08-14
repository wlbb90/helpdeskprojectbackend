package com.wagner.helpdesk;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.wagner.helpdesk.domain.Chamado;
import com.wagner.helpdesk.domain.Cliente;
import com.wagner.helpdesk.domain.Tecnico;
import com.wagner.helpdesk.domain.enums.Perfil;
import com.wagner.helpdesk.domain.enums.Prioridade;
import com.wagner.helpdesk.domain.enums.Status;
import com.wagner.helpdesk.repositories.ChamadoRepository;
import com.wagner.helpdesk.repositories.ClienteRepository;
import com.wagner.helpdesk.repositories.TecnicoRepository;

@SpringBootApplication
public class HelpdeskApplication implements CommandLineRunner{

	@Autowired
	private TecnicoRepository tecnicoRepository;
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private ChamadoRepository chamadoRepository;
	
	public static void main(String[] args) {
		SpringApplication.run(HelpdeskApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Tecnico tec1 = new Tecnico(null, "Bill Gates", "76045777093", "bill@mail.com", "123");
		tec1.addPerfil(Perfil.ADMIN);
		
		Cliente cli1 = new Cliente(null, "Linus Torvalds", "70511744013", "linus@mail.com", "123");
		
		Chamado cha1 = new Chamado(null, Prioridade.MEDIA, Status.ANDAMENTO,  "Chamado 01", "primeiro chamado", tec1, cli1);
		
		tecnicoRepository.saveAll(Arrays.asList(tec1));
		
		clienteRepository.saveAll(Arrays.asList(cli1));
		
		chamadoRepository.saveAll(Arrays.asList(cha1));
		
		
	}

	@Bean
	public CommandLineRunner commandLineRunner() {
		return args -> {
			System.out.println("*****************************************************");
			System.out.println("* *");
			System.out.println("* APLICAÇÃO HELPDESK INICIADA COM SUCESSO!      *");
			System.out.println("* *");
			System.out.println("*****************************************************");
		};
	}
}