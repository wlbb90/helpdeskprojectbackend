package com.wagner.helpdesk.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.wagner.helpdesk.service.DBService;

/**
 * Classe de configuração para o perfil de teste da aplicação.
 *
 * <p>
 * Esta classe é responsável por inicializar dados de teste no banco de dados
 * quando a aplicação é executada com o perfil "test". Ela utiliza o serviço
 * {@link DBService} para popular o banco de dados com registros pré-definidos,
 * permitindo testes e desenvolvimento sem depender de dados reais.
 * </p>
 *
 * <p>
 * Anotações utilizadas:
 * <ul>
 *   <li>{@link Configuration}: Indica que esta classe contém definições de beans do Spring.</li>
 *   <li>{@link Profile("test")}: Faz com que esta configuração seja ativada apenas
 *       quando o perfil "test" estiver ativo.</li>
 * </ul>
 * </p>
 * 
 * Autor: Wagner Braga
 */
@Configuration
@Profile("test")
public class TestConfig {

    /** Serviço responsável por popular o banco de dados com dados de teste. */
    @Autowired
    private DBService dbService;

    /**
     * Método que instancia e popula o banco de dados com dados iniciais para teste.
     *
     * <p>
     * Este método é anotado com {@link Bean}, garantindo que seja executado pelo Spring
     * durante a inicialização do contexto da aplicação quando o perfil "test" estiver ativo.
     * </p>
     *
     * <p>
     * Ele delega a responsabilidade de criar os registros ao {@link DBService}.
     * </p>
     */
    @Bean
    public void instaciaDB() {
        this.dbService.instaciaDB();
    }
}
