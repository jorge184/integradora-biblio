package com.biblioteca.principal.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return PasswordEncoderFactories.createDelegatingPasswordEncoder();}
 @Bean UserDetailsService users(@Value("${API_USER:}") String username,@Value("${API_PASS:}") String password,PasswordEncoder encoder){
   if(username.isBlank()||password.isBlank()) throw new IllegalStateException("API_USER y API_PASS son obligatorios");
   return new InMemoryUserDetailsManager(User.withUsername(username).password(encoder.encode(password)).authorities("API_WRITE").build());
 }
 @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
   return http.csrf(c->c.disable()).authorizeHttpRequests(a->a.requestMatchers(HttpMethod.GET,"/api/**").permitAll().requestMatchers("/api/**").authenticated().anyRequest().permitAll()).httpBasic(Customizer.withDefaults()).build();
 }
}
