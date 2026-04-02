package br.com.estudos.configuration;

import br.com.estudos.service.MyUserDetailService;
import br.com.estudos.suporte.encode.PlainTextPasswordEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  private final MyUserDetailService myUserDetailService;

  public SecurityConfig(MyUserDetailService myUserDetailService) {
    this.myUserDetailService = myUserDetailService;
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new PlainTextPasswordEncoder();
  }

  @Bean
  public DaoAuthenticationProvider authenticationProvider() {
    DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
    authProvider.setUserDetailsService(
        myUserDetailService); // Define o UserDetailsService personalizado
    authProvider.setPasswordEncoder(passwordEncoder()); // Define o codificador de senha
    return authProvider;
  }

  @Bean
  public AuthenticationManager authenticationManager(
      AuthenticationConfiguration authenticationConfiguration) throws Exception {
    return authenticationConfiguration.getAuthenticationManager();
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http.authorizeHttpRequests(
        customizer -> {
          customizer.requestMatchers("/public").permitAll();
          customizer.requestMatchers("/logout").permitAll();
          customizer.anyRequest().authenticated();
        });
    return http.build();
  }
}
