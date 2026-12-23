package com.careertrack.configuration.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.head;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class SecurityConfigurationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void shouldAllowAnonymousHealthRequest() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void shouldAllowAnonymousHeadHealthRequest() throws Exception {
        mockMvc.perform(head("/actuator/health"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldNotExposeHealthComponents() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.components").doesNotExist());
    }

    @Test
    void shouldNotExposeHealthDetails() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.details").doesNotExist());
    }

    @Test
    void shouldDenyActuatorEnvironmentEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/env"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldDenyActuatorBeansEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/beans"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldDenyActuatorMetricsEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldDenyActuatorDiscoveryEndpoint() throws Exception {
        mockMvc.perform(get("/actuator"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldDenyUnknownApiEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/private"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldDenyAuthenticatedAccessToUnapprovedEndpoint()
            throws Exception {

        mockMvc.perform(get("/api/v1/private")
                        .with(user("test-user")))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldRejectPostWithoutCsrfToken() throws Exception {
        mockMvc.perform(post("/api/v1/private"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldRejectPostEvenWithValidCsrfToken() throws Exception {
        mockMvc.perform(post("/api/v1/private")
                        .with(csrf()))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldRejectPostToHealthEndpoint() throws Exception {
        mockMvc.perform(post("/actuator/health")
                        .with(csrf()))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldDenyDefaultLoginPage() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldNotAdvertiseHttpBasicAuthentication() throws Exception {
        mockMvc.perform(get("/api/v1/private"))
                .andExpect(status().isForbidden())
                .andExpect(header().doesNotExist("WWW-Authenticate"));
    }

    @Test
    void shouldIncludeFrameProtectionHeader() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(header().string(
                        "X-Frame-Options",
                        "DENY"
                ));
    }

    @Test
    void shouldIncludeContentTypeProtectionHeader() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(header().string(
                        "X-Content-Type-Options",
                        "nosniff"
                ));
    }

    @Test
    void shouldIncludeCacheProtectionHeader() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(header().string(
                        "Cache-Control",
                        "no-cache, no-store, max-age=0, must-revalidate"
                ));
    }

    @Test
    void shouldIncludeHstsHeaderForSecureRequests() throws Exception {
        mockMvc.perform(get("/actuator/health")
                        .secure(true))
                .andExpect(header().exists(
                        "Strict-Transport-Security"
                ));
    }

    @Test
    void shouldNotCreateDefaultUserDetailsService() {
        assertTrue(
                applicationContext
                        .getBeansOfType(UserDetailsService.class)
                        .isEmpty(),
                "No default UserDetailsService should exist"
        );
    }
}
