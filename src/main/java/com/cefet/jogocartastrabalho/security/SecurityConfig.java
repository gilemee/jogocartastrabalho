package com.cefet.jogocartastrabalho.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable()).cors(cors -> Customizer.withDefaults())

				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.authorizeHttpRequests(auth -> auth

						// Documentação da API
						.requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

						// Rotas públicas
						.requestMatchers(HttpMethod.POST, "/login").permitAll()
						.requestMatchers(HttpMethod.POST, "/usuarios").permitAll()
						.requestMatchers(HttpMethod.GET, "/usuarios/existe").permitAll()

						// Somente administrador
						.requestMatchers(HttpMethod.GET, "/usuarios").hasRole("ADMINISTRADOR")
						.requestMatchers(HttpMethod.GET, "/decks").hasRole("ADMINISTRADOR")

						// Rotas privadas para os dois perfis
						.requestMatchers("/usuarios/**").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						.requestMatchers(HttpMethod.GET, "/decks/{id}").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						
						.requestMatchers("/arquivos/**").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						
						.requestMatchers("/elementos").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						.requestMatchers("/elementos/**").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						.requestMatchers("/simbolos").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						.requestMatchers("/simbolos/**").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						.requestMatchers("/monstros").hasAnyRole("JOGADOR", "ADMINISTRADOR")
						.requestMatchers("/monstros/**").hasAnyRole("JOGADOR", "ADMINISTRADOR")

						// somente jogador
						.requestMatchers("/decks/**").hasRole("JOGADOR")

						// Demais rotas exigem autenticação
						.anyRequest().authenticated());

		http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}