package dev.sumana.smartcommerce.inventory.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean SecurityFilterChain security(HttpSecurity http,@Value("${app.security.enabled:false}") boolean enabled) throws Exception {
  http.csrf(csrf->csrf.disable());
  if(!enabled)http.authorizeHttpRequests(a->a.anyRequest().permitAll());
  else http.authorizeHttpRequests(a->a.requestMatchers("/actuator/health","/actuator/info").permitAll().requestMatchers(HttpMethod.GET,"/api/v1/products/**").permitAll().anyRequest().authenticated()).oauth2ResourceServer(o->o.jwt(j->{}));
  return http.build();
 }
}
