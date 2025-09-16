package com.wagner.helpdesk.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.wagner.helpdesk.security.JWTAuthenticationFilter;
import com.wagner.helpdesk.security.JWTAuthorizationFilter;
import com.wagner.helpdesk.security.JWTUtil;

/**
 * Classe de configuração central de segurança da aplicação.
 *
 * <p>
 * Esta classe é responsável por configurar o Spring Security, definindo:
 * </p>
 * <ul>
 *   <li>Quais endpoints são públicos (ex.: console H2 em desenvolvimento).</li>
 *   <li>Autenticação usando {@link UserDetailsService}.</li>
 *   <li>Filtros JWT para autenticação e autorização.</li>
 *   <li>Habilitação de CORS e desabilitação de CSRF para uso de tokens.</li>
 *   <li>Política de sessão sem estado (STATELESS).</li>
 * </ul>
 *
 * <p>
 * Anotações:
 * <ul>
 *   <li>{@link EnableWebSecurity}: Ativa o módulo Web Security do Spring.</li>
 *   <li>{@link EnableGlobalMethodSecurity(prePostEnabled = true)}: Permite o uso de anotações
 *       como {@code @PreAuthorize} nos controllers.</li>
 * </ul>
 * </p>
 *
 * Autor: Wagner Braga
 */
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    /** Endpoints que podem ser acessados sem autenticação (ex.: console do H2). */
    private static final String[] PUBLIC_MATCHES = { "/h2-console/**" };

    /** Ambiente da aplicação (profiles ativos etc.), usado para liberar recursos específicos em dev/test. */
    @Autowired
    private Environment env;

    /** Utilitário para geração e validação de tokens JWT. */
    @Autowired
    private JWTUtil jwtUtil;

    /** Serviço que carrega os dados de usuário (username, senha, perfis) para autenticação. */
    @Autowired
    private UserDetailsService userDetailsService;

    /**
     * Configura as regras de segurança HTTP da aplicação.
     *
     * <p>
     * Passo a passo:
     * <ol>
     *   <li>Se o profile "test" estiver ativo, desabilita cabeçalhos que bloqueiam frames
     *       (necessário para exibir o console H2).</li>
     *   <li>Habilita CORS e desabilita CSRF (JWT protege contra falsificação).</li>
     *   <li>Adiciona filtros de autenticação e autorização JWT.</li>
     *   <li>Permite acesso irrestrito apenas às rotas em {@code PUBLIC_MATCHES}.</li>
     *   <li>Define política de sessão como STATELESS (cada requisição traz seu token).</li>
     * </ol>
     * </p>
     *
     * @param http objeto de configuração de segurança HTTP
     * @throws Exception em caso de erro de configuração
     */
    @Override
    protected void configure(HttpSecurity http) throws Exception {

        // Libera frames apenas para o profile de teste (H2 console)
        if (Arrays.asList(env.getActiveProfiles()).contains("test")) {
            http.headers().frameOptions().disable();
        }

        // Habilita CORS e desabilita CSRF, pois JWT já protege contra ataques
        http.cors().and().csrf().disable();

        // Filtro que autentica o usuário e gera token JWT
        http.addFilter(new JWTAuthenticationFilter(authenticationManager(), jwtUtil));

        // Filtro que valida o token JWT das requisições
        http.addFilter(new JWTAuthorizationFilter(authenticationManager(), jwtUtil, userDetailsService));

        // Configura acesso público e exige autenticação nas demais rotas
        http.authorizeRequests()
            .antMatchers(PUBLIC_MATCHES).permitAll()
            .anyRequest().authenticated();

        // Define política de sessão como STATELESS
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
    }

    /**
     * Configura a autenticação da aplicação.
     *
     * <p>
     * Define qual serviço usar para buscar usuários e qual algoritmo de hash para senhas.
     * </p>
     *
     * @param auth objeto de configuração de autenticação
     * @throws Exception caso ocorra erro de configuração
     */
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(bCryptPasswordEncoder());
    }

    /**
     * Configuração de CORS (Cross-Origin Resource Sharing).
     *
     * <p>
     * Permite que frontends em domínios diferentes consumam a API com métodos REST específicos.
     * </p>
     *
     * @return {@link CorsConfigurationSource} configurado para toda a aplicação
     */
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration().applyPermitDefaultValues();
        configuration.setAllowedMethods(Arrays.asList("POST", "GET", "PUT", "DELETE", "OPTIONS"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    /**
     * Bean que disponibiliza {@link BCryptPasswordEncoder} para
     * criptografar e validar senhas de forma segura.
     *
     * @return instância de {@link BCryptPasswordEncoder}
     */
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
