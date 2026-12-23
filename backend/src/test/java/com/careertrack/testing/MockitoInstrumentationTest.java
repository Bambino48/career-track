package com.careertrack.testing;

import java.lang.management.ManagementFactory;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Verifies the Mockito instrumentation configuration used
 * by the CareerTrack automated test environment.
 */
class MockitoInstrumentationTest {

    @Test
    void shouldLoadMockitoAsExplicitJavaAgent() {

        List<String> jvmArguments =
            ManagementFactory.getRuntimeMXBean()
                .getInputArguments();

        boolean mockitoAgentPresent = jvmArguments.stream()
            .anyMatch(argument ->
                argument.startsWith("-javaagent:")
                    && argument.contains("mockito-core")
            );

        Assertions.assertTrue(
            mockitoAgentPresent,
            "Mockito must be loaded as an explicit Java agent."
        );
    }

    @Test
    void shouldDisableDynamicAgentLoading() {

        List<String> jvmArguments =
            ManagementFactory.getRuntimeMXBean()
                .getInputArguments();

        Assertions.assertTrue(
            jvmArguments.contains(
                "-XX:-EnableDynamicAgentLoading"
            ),
            "Dynamic Java agent loading must be disabled."
        );
    }

    @Test
    void shouldMockFinalClassWithoutDynamicAgentLoading() {

        FinalDependency dependency =
            Mockito.mock(FinalDependency.class);

        Mockito.when(dependency.getValue())
            .thenReturn("MOCKED");

        Assertions.assertEquals(
            "MOCKED",
            dependency.getValue()
        );

        Mockito.verify(dependency).getValue();
    }

    /**
     * Final test fixture used to exercise inline mocking.
     */
    static final class FinalDependency {

        final String getValue() {
            return "ORIGINAL";
        }
    }
}
