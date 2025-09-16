package com.wagner.helpdesk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Classe principal da aplicação Helpdesk.
 *
 * <p>
 * Responsável por inicializar a aplicação Spring Boot.
 * Esta classe contém o método {@link #main(String[])} que é o ponto de entrada da aplicação.
 * </p>
 *
 * <p>
 * Anotações:
 * <ul>
 *   <li>{@link SpringBootApplication}: Indica que esta é a classe principal de configuração do Spring Boot,
 *       habilitando auto-configuração, varredura de componentes e configuração de beans.</li>
 * </ul>
 * </p>
 *
 * Autor: Wagner Braga
 */
@SpringBootApplication
public class HelpdeskApplication {

    /**
     * Ponto de entrada da aplicação.
     *
     * <p>
     * Este método inicia o contexto Spring e toda a infraestrutura da aplicação.
     * </p>
     *
     * @param args argumentos de linha de comando (opcional)
     */
    public static void main(String[] args) {
        SpringApplication.run(HelpdeskApplication.class, args);
    }

    /**
     * Bean que executa uma ação ao iniciar a aplicação.
     *
     * <p>
     * Neste exemplo, imprime uma mensagem de inicialização no console informando
     * que a aplicação Helpdesk foi iniciada com sucesso.
     * </p>
     *
     * @return {@link CommandLineRunner} responsável por executar a lógica ao iniciar a aplicação
     */
    @Bean
    public CommandLineRunner commandLineRunner() {
        return args -> {
            System.out.println("*****************************************************");
            System.out.println("*                                                   *");
            System.out.println("*  APLICAÇÃO HELPDESK INICIADA COM SUCESSO!        *");
            System.out.println("*                                                   *");
            System.out.println("*****************************************************");
        };
    }
}
