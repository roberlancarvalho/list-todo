package com.example.todo

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.provisioning.InMemoryUserDetailsManager
import org.springframework.security.web.SecurityFilterChain

@Configuration
class SecurityConfig {

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .headers { headers ->
                // Necessário para o H2 Console (usa <frame>)
                headers.frameOptions { frame -> frame.sameOrigin() }
            }
            .authorizeHttpRequests { auth ->
                auth.requestMatchers("/hello", "/h2-console/**").permitAll()
                auth.anyRequest().authenticated()
            }
            .httpBasic { } // ou .formLogin { } se quiser tela de login
        return http.build()
    }

    @Bean
    fun users(): UserDetailsService {
        val user = User.withUsername("admin")
            .password("{noop}123")  // {noop} = sem encoder (apenas DEV)
            .roles("USER")
            .build()
        return InMemoryUserDetailsManager(user)
    }
}
