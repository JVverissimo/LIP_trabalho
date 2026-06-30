package Lip.ES.ufc.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Desabilita o CSRF (necessário para testar APIs REST como POST/PATCH/DELETE sem tokens complicados)
            .csrf(csrf -> csrf.disable())
            
            // Configura as regras de autorização de rotas
            .authorizeHttpRequests(auth -> auth
                // Libera explicitamente os endpoints de cadastro e login de usuários
                .requestMatchers("/api/usuarios/cadastrar", "/api/usuarios/login").permitAll()
                
                // Exige autenticação para qualquer outra rota (como o gerenciamento de tarefas)
                .anyRequest().authenticated()
            );

        return http.build();
    }
}