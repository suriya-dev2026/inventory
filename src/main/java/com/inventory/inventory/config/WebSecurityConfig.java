package com.inventory.inventory.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.inventory.inventory.service.AuthService;
import com.inventory.inventory.utility.JwtUtility;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    private final JwtUtility jwtUtility;

    private final AuthService authService;

    public WebSecurityConfig(JwtUtility jwtUtility,AuthService authService){
        super();
        this.jwtUtility = jwtUtility;
        this.authService = authService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity
            .csrf(csrf ->csrf.disable())
            .authorizeHttpRequests(
                request -> request
                .requestMatchers("user/register","user/login").permitAll()
                .anyRequest().authenticated()
            )
            // .httpBasic(Customizer.withDefaults())
            .addFilterBefore(new AuthFilter(jwtUtility,authService),UsernamePasswordAuthenticationFilter.class);
            return httpSecurity.build();
    }
    
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
