package com.wagner.helpdesk.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.wagner.helpdesk.service.DBService;

/**
 * Classe de configuração específica para o ambiente de desenvolvimento (dev).
 *
 * <p>
 * Responsável por:
 * <ul>
 *   <li>Verificar se o Hibernate está configurado para criar o schema do banco de dados.</li>
 *   <li>Inicializar a base de dados com dados de teste chamando {@link DBService#instaciaDB()}.</li>
 * </ul>
 * </p>
 *
 * <p>
 * Anotações:
 * <ul>
 *   <li>{@link Configuration}: Indica que esta classe contém definições de beans para o Spring.</li>
 *   <li>{@link Profile("dev")}: Indica que esta configuração só será carregada quando o profile ativo for "dev".</li>
 * </ul>
 * </p>
 * 
 * Autor: Wagner Braga
 */
@Configuration
@Profile("dev")
public class DevConfig {

    /** Serviço responsável por popular a base de dados com dados iniciais. */
    @Autowired
    private DBService dbService;
    
    /**
     * Valor da propriedade spring.jpa.hibernate.ddl-auto do application.properties.
     * Usado para verificar se o schema deve ser criado.
     */
    @Value("${spring.jpa.hibernate.ddl-auto}")
    private String value;
    
    /**
     * Bean que inicializa a base de dados caso o Hibernate esteja configurado para criar o schema.
     *
     * <p>
     * Lógica:
     * <ol>
     *   <li>Verifica se a propriedade {@code spring.jpa.hibernate.ddl-auto} é igual a "create".</li>
     *   <li>Se verdadeiro, chama {@link DBService#instaciaDB()} para popular o banco com dados iniciais.</li>
     *   <li>Retorna false para atender ao requisito de tipo de retorno, mas o objetivo principal é executar a inicialização.</li>
     * </ol>
     * </p>
     *
     * @return sempre {@code false}, apenas para atender à assinatura do bean
     */
    @Bean
    public boolean instaciaDB() {
        if (value.equals("create")) {
            this.dbService.instaciaDB();            
        }
        
        return false;
    }
}
