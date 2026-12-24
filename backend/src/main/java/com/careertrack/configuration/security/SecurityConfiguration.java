package com.careertrack.configuration.security;

import jakarta.servlet.DispatcherType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.Http403ForbiddenEntryPoint;

/**
 * Defines the initial security policy for the CareerTrack API.
 *
 * <p>Only explicitly approved public endpoints and internal
 * error dispatches are permitted.
 */
@Configuration(proxyBeanMethods = false)
public class SecurityConfiguration {

    /**
     * Configures the application security filter chain.
     *
     * @param http the HTTP security configuration builder
     * @return the configured security filter chain
     * @throws Exception if the security configuration fails
     */
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http)
        throws Exception {

        http
            .authorizeHttpRequests(authorize -> authorize

                .dispatcherTypeMatchers(
                    DispatcherType.ERROR
                ).permitAll()

                .requestMatchers(
                    HttpMethod.GET,
                    "/actuator/health"
                ).permitAll()

                .requestMatchers(
                    HttpMethod.HEAD,
                    "/actuator/health"
                ).permitAll()

                .requestMatchers(
                    HttpMethod.GET,
                    "/api/v1/status"
                ).permitAll()

                .requestMatchers(
                    HttpMethod.HEAD,
                    "/api/v1/status"
                ).permitAll()

                .anyRequest().denyAll()
            )

            .csrf(Customizer.withDefaults())

            .httpBasic(AbstractHttpConfigurer::disable)

            .formLogin(AbstractHttpConfigurer::disable)

            .logout(AbstractHttpConfigurer::disable)

            .requestCache(AbstractHttpConfigurer::disable)

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.IF_REQUIRED
                )
            )

            .exceptionHandling(exceptions ->
                exceptions.authenticationEntryPoint(
                    new Http403ForbiddenEntryPoint()
                )
            )

            .headers(headers -> headers

                .frameOptions(frame -> frame.deny())

                .contentTypeOptions(
                    Customizer.withDefaults()
                )

                .cacheControl(
                    Customizer.withDefaults()
                )

                .httpStrictTransportSecurity(
                    Customizer.withDefaults()
                )
            );

        return http.build();
    }
}
