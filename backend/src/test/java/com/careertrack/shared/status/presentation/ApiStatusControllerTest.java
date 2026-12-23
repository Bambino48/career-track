package com.careertrack.shared.status.presentation;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ApiStatusControllerTest {

    private static final String STATUS_ENDPOINT = "/api/v1/status";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnOkForAnonymousRequest() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    void shouldReturnJsonContentType() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.content()
                        .contentTypeCompatibleWith(
                                MediaType.APPLICATION_JSON
                        )
        );
    }

    @Test
    void shouldReturnApplicationName() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.application")
                        .value("CareerTrack")
        );
    }

    @Test
    void shouldReturnAvailabilityStatus() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.status")
                        .value("AVAILABLE")
        );
    }

    @Test
    void shouldReturnApiVersion() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.apiVersion")
                        .value("v1")
        );
    }

    @Test
    void shouldReturnOnlyExpectedPublicFields() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$").isMap()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.length()")
                        .value(3)
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.application")
                        .value("CareerTrack")
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.status")
                        .value("AVAILABLE")
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.apiVersion")
                        .value("v1")
        );
    }

    @Test
    void shouldAllowHeadRequest() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.head(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    void shouldAllowAuthenticatedRequest() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
                        .with(
                                SecurityMockMvcRequestPostProcessors
                                        .user("test-user")
                        )
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    void shouldRejectUnsupportedResponseMediaType()
            throws Exception {

        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
                        .accept(MediaType.APPLICATION_XML)
        ).andExpect(
                MockMvcResultMatchers.status().isNotAcceptable()
        );
    }

    @Test
    void shouldRejectPostRequest() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.post(STATUS_ENDPOINT)
                        .with(
                                SecurityMockMvcRequestPostProcessors.csrf()
                        )
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    void shouldRejectPutRequest() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.put(STATUS_ENDPOINT)
                        .with(
                                SecurityMockMvcRequestPostProcessors.csrf()
                        )
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    void shouldRejectPatchRequest() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.patch(STATUS_ENDPOINT)
                        .with(
                                SecurityMockMvcRequestPostProcessors.csrf()
                        )
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    void shouldRejectDeleteRequest() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.delete(STATUS_ENDPOINT)
                        .with(
                                SecurityMockMvcRequestPostProcessors.csrf()
                        )
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    void shouldRejectUnapprovedNestedEndpoint() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(
                        STATUS_ENDPOINT + "/internal"
                )
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    void shouldRejectUnapprovedApiEndpoint() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get("/api/v1/private")
        ).andExpect(
                MockMvcResultMatchers.status().isForbidden()
        );
    }

    @Test
    void shouldIncludeContentTypeProtectionHeader()
            throws Exception {

        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.header().string(
                        "X-Content-Type-Options",
                        "nosniff"
                )
        );
    }

    @Test
    void shouldIncludeFrameProtectionHeader() throws Exception {
        mockMvc.perform(
                MockMvcRequestBuilders.get(STATUS_ENDPOINT)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        ).andExpect(
                MockMvcResultMatchers.header().string(
                        "X-Frame-Options",
                        "DENY"
                )
        );
    }
}
