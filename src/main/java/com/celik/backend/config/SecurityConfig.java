package com.celik.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/mypages/**").hasRole("MEMBER")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public UserDetailsService users() {
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin")
                .roles("ADMIN")
                .build();

        UserDetails member1 = User.withDefaultPasswordEncoder()
                .username("anna@mail.com")
                .password("password")
                .roles("MEMBER")
                .build();

        UserDetails member2 = User.withDefaultPasswordEncoder()
                .username("erik@mail.com")
                .password("password")
                .roles("MEMBER")
                .build();

        UserDetails member3 = User.withDefaultPasswordEncoder()
                .username("maria@mail.com")
                .password("password")
                .roles("MEMBER")
                .build();

        UserDetails member4 = User.withDefaultPasswordEncoder()
                .username("lars@mail.com")
                .password("password")
                .roles("MEMBER")
                .build();

        UserDetails member5 = User.withDefaultPasswordEncoder()
                .username("sofia@mail.com")
                .password("password")
                .roles("MEMBER")
                .build();

        return new InMemoryUserDetailsManager(admin, member1, member2, member3, member4, member5);
    }
}