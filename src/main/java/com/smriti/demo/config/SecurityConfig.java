package com.smriti.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        System.out.println("PasswordEncoder bean created");
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        System.out.println("AuthenticationManager bean created");
        return config.getAuthenticationManager();
    }

    @Bean
   public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    System.out.println("SecurityFilterChain bean created");
    http.csrf().disable()
        .authorizeHttpRequests(authz -> authz
            .requestMatchers("/", "/login", "/css/**", "/js/**", "/images/**").permitAll()
            .requestMatchers("/admin/**").hasAuthority("ADMIN") // Change this
            .requestMatchers("/teacher/**").hasAnyAuthority("TEACHER", "ADMIN") // And these
            .requestMatchers("/student/**").hasAnyAuthority("STUDENT", "TEACHER", "ADMIN")
            .requestMatchers("/parent/**").hasAnyAuthority("PARENT", "ADMIN")
            .anyRequest().authenticated()
        )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/dashboard", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );
        System.out.println("SecurityFilterChain bean created");
        return http.build();
    }
}