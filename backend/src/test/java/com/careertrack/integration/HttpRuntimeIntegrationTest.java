package com.careertrack.integration;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Verifies the actual HTTP behavior of the CareerTrack API
 * through the embedded servlet container.
 */
@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@ActiveProfiles("test")
class HttpRuntimeIntegrationTest {

    private static final Duration REQUEST_TIMEOUT =
        Duration.ofSeconds(10);

    private static final ObjectMapper OBJECT_MAPPER =
        new ObjectMapper();

    private static final HttpClient HTTP_CLIENT =
        HttpClient.newBuilder()
            .connectTimeout(REQUEST_TIMEOUT)
            .followRedirects(HttpClient.Redirect.NEVER)
            .proxy(new ProxySelector() {

                @Override
                public List<Proxy> select(URI uri) {
                    return List.of(Proxy.NO_PROXY);
                }

                @Override
                public void connectFailed(
                    URI uri,
                    SocketAddress address,
                    IOException exception
                ) {
                    // No proxy is used.
                }
            })
            .build();

    @LocalServerPort
    private int port;

    @AfterAll
    static void closeHttpClient() {
        HTTP_CLIENT.close();
    }

    @Test
    void shouldReturnStatusThroughRealHttpServer()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/api/v1/status",
            "application/json"
        );

        Assertions.assertEquals(200, response.statusCode());

        JsonNode body = OBJECT_MAPPER.readTree(
            response.body()
        );

        assertTextField(
            body,
            "application",
            "CareerTrack"
        );

        assertTextField(
            body,
            "status",
            "AVAILABLE"
        );

        assertTextField(
            body,
            "apiVersion",
            "v1"
        );

        Assertions.assertEquals(3, body.size());
    }

    @Test
    void shouldPreserveNotAcceptableHttpStatus()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/api/v1/status",
            "application/xml"
        );

        Assertions.assertEquals(
            406,
            response.statusCode(),
            "Internal error dispatch must preserve HTTP 406."
        );
    }

    @Test
    void shouldDenyDirectAccessToErrorEndpoint()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/error",
            "application/json"
        );

        Assertions.assertEquals(
            403,
            response.statusCode(),
            "Direct access to the error endpoint must remain denied."
        );
    }

    @Test
    void shouldExposeOnlyMinimalHealthInformation()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/actuator/health",
            "application/json"
        );

        Assertions.assertEquals(200, response.statusCode());

        JsonNode body = OBJECT_MAPPER.readTree(
            response.body()
        );

        assertTextField(
            body,
            "status",
            "UP"
        );

        Assertions.assertEquals(
            1,
            body.size(),
            "Health must expose only the status field."
        );

        Assertions.assertFalse(body.has("groups"));
        Assertions.assertFalse(body.has("components"));
        Assertions.assertFalse(body.has("details"));
    }

    @Test
    void shouldDenyAccessToSensitiveActuatorEndpoint()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/actuator/env",
            "application/json"
        );

        Assertions.assertEquals(
            403,
            response.statusCode()
        );
    }

    @Test
    void shouldDenyAccessToUnknownApiEndpoint()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/api/v1/private",
            "application/json"
        );

        Assertions.assertEquals(
            403,
            response.statusCode()
        );
    }

    @Test
    void shouldPreserveSecurityHeaders()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/api/v1/status",
            "application/json"
        );

        Assertions.assertEquals(200, response.statusCode());

        Assertions.assertEquals(
            "DENY",
            response.headers()
                .firstValue("X-Frame-Options")
                .orElse("")
        );

        Assertions.assertEquals(
            "nosniff",
            response.headers()
                .firstValue("X-Content-Type-Options")
                .orElse("")
        );

        String cacheControl = response.headers()
            .firstValue("Cache-Control")
            .orElse("");

        Assertions.assertTrue(
            cacheControl.contains("no-store")
        );

        Assertions.assertTrue(
            cacheControl.contains("no-cache")
        );
    }

    @Test
    void shouldNotDiscloseInternalErrorInformation()
        throws IOException, InterruptedException {

        HttpResponse<String> response = sendGet(
            "/api/v1/status",
            "application/xml"
        );

        Assertions.assertEquals(406, response.statusCode());

        String body = response.body();

        Assertions.assertFalse(
            body.contains("HttpMediaTypeNotAcceptableException")
        );

        Assertions.assertFalse(
            body.contains("org.springframework")
        );

        Assertions.assertFalse(
            body.contains("com.careertrack")
        );

        Assertions.assertFalse(
            body.contains("\"trace\"")
        );

        Assertions.assertFalse(
            body.contains("\"exception\"")
        );

        Assertions.assertFalse(
            body.contains("\"message\"")
        );

        Assertions.assertFalse(
            body.contains("\"path\"")
        );
    }

    /**
     * Verifies that a JSON field exists, is textual,
     * and contains the expected value.
     *
     * @param body the JSON response body
     * @param fieldName the expected field name
     * @param expectedValue the expected string value
     */
    private static void assertTextField(
        JsonNode body,
        String fieldName,
        String expectedValue
    ) {

        Assertions.assertTrue(
            body.isObject(),
            "The response body must be a JSON object."
        );

        JsonNode field = body.path(fieldName);

        Assertions.assertTrue(
            field.isString(),
            "JSON field must be textual: " + fieldName
        );

        Assertions.assertEquals(
            expectedValue,
            field.stringValue(),
            "Unexpected value for JSON field: " + fieldName
        );
    }

    private HttpResponse<String> sendGet(
        String path,
        String accept
    ) throws IOException, InterruptedException {

        URI uri = URI.create(
            "http://127.0.0.1:" + port + path
        );

        HttpRequest request = HttpRequest.newBuilder()
            .uri(uri)
            .timeout(REQUEST_TIMEOUT)
            .header("Accept", accept)
            .GET()
            .build();

        return HTTP_CLIENT.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );
    }
}
