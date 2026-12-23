package com.careertrack.configuration.web;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ActiveProfiles;

/**
 * Verifies the error disclosure configuration used by
 * the CareerTrack application.
 */
@SpringBootTest
@ActiveProfiles("test")
class ErrorConfigurationTest {

    private static final String ERROR_PROPERTY_PREFIX =
        "spring.web.error.";

    @Autowired
    private Environment environment;

    @Test
    void shouldNeverIncludeErrorMessages() {

        Assertions.assertEquals(
            "never",
            environment.getRequiredProperty(
                ERROR_PROPERTY_PREFIX + "include-message"
            )
        );
    }

    @Test
    void shouldNeverIncludeBindingErrors() {

        Assertions.assertEquals(
            "never",
            environment.getRequiredProperty(
                ERROR_PROPERTY_PREFIX + "include-binding-errors"
            )
        );
    }

    @Test
    void shouldNeverIncludeStackTraces() {

        Assertions.assertEquals(
            "never",
            environment.getRequiredProperty(
                ERROR_PROPERTY_PREFIX + "include-stacktrace"
            )
        );
    }

    @Test
    void shouldNotIncludeExceptionClassNames() {

        Assertions.assertFalse(
            environment.getRequiredProperty(
                ERROR_PROPERTY_PREFIX + "include-exception",
                Boolean.class
            )
        );
    }

    @Test
    void shouldNeverIncludeRequestPaths() {

        Assertions.assertEquals(
            "never",
            environment.getRequiredProperty(
                ERROR_PROPERTY_PREFIX + "include-path"
            )
        );
    }

    @Test
    void shouldDisableWhitelabelErrorPage() {

        Assertions.assertFalse(
            environment.getRequiredProperty(
                ERROR_PROPERTY_PREFIX + "whitelabel.enabled",
                Boolean.class
            )
        );
    }

    @Test
    void shouldNotUseDeprecatedErrorProperties() {

        String[] deprecatedProperties = {
            "server.error.include-message",
            "server.error.include-binding-errors",
            "server.error.include-stacktrace",
            "server.error.include-exception",
            "server.error.include-path",
            "server.error.path",
            "server.error.whitelabel.enabled"
        };

        for (String property : deprecatedProperties) {

            Assertions.assertFalse(
                environment.containsProperty(property),
                "Deprecated property must not be configured: "
                    + property
            );
        }
    }
}
