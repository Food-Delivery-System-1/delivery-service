//package com.foodDelivery.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//            .csrf(csrf -> csrf.disable())
//            .authorizeHttpRequests(auth -> auth
//                .anyRequest().permitAll()
//            )
//            .httpBasic(basic -> basic.disable())     // 🔴 disable basic auth
//            .formLogin(form -> form.disable());     // 🔴 disable login page
//
//        return http.build();
//    }
//}

package com.foodDelivery.config;

import com.foodDelivery.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .cors(AbstractHttpConfigurer::disable)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Public endpoints - MUST come first
                .requestMatchers("/api/v1/auth/**").permitAll()
                .requestMatchers("/api/v1/test/**").permitAll()
                .requestMatchers("/error").permitAll()
                
                // Agent endpoints - require DELIVERY_AGENT role
                .requestMatchers("/api/v1/agents/me").hasRole("DELIVERY_AGENT")
                .requestMatchers("/api/v1/agents/me/status").hasRole("DELIVERY_AGENT")
                .requestMatchers("/api/v1/agents/me/location").hasRole("DELIVERY_AGENT")
                .requestMatchers("/api/v1/deliveries/my-agent-deliveries").hasRole("DELIVERY_AGENT")
                .requestMatchers(HttpMethod.PUT, "/api/v1/deliveries/*/status").hasRole("DELIVERY_AGENT")
                .requestMatchers(HttpMethod.POST, "/api/v1/deliveries/*/location").hasRole("DELIVERY_AGENT")
                
                // Customer endpoints - require USER role
                .requestMatchers("/api/v1/deliveries/my-deliveries").hasRole("USER")
                .requestMatchers(HttpMethod.GET, "/api/v1/deliveries/order/*").hasAnyRole("USER", "DELIVERY_AGENT")
                .requestMatchers(HttpMethod.GET, "/api/v1/deliveries/*/tracking").hasAnyRole("USER", "DELIVERY_AGENT")
                
                // Admin endpoints
                .requestMatchers("/api/v1/agents/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/v1/deliveries/*/assign").hasRole("ADMIN")
                
                // For testing - allow delivery creation without auth (temporary)
                .requestMatchers(HttpMethod.POST, "/api/v1/deliveries").permitAll()
                
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}

