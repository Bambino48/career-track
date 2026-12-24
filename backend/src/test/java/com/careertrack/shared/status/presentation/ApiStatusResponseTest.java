package com.careertrack.shared.status.presentation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ApiStatusResponseTest {

    @Test
    void shouldPreserveApplicationName() {
        ApiStatusResponse response = new ApiStatusResponse(
                "CareerTrack",
                "AVAILABLE",
                "v1"
        );

        Assertions.assertEquals("CareerTrack", response.application());
    }

    @Test
    void shouldPreserveAvailabilityStatus() {
        ApiStatusResponse response = new ApiStatusResponse(
                "CareerTrack",
                "AVAILABLE",
                "v1"
        );

        Assertions.assertEquals("AVAILABLE", response.status());
    }

    @Test
    void shouldPreserveApiVersion() {
        ApiStatusResponse response = new ApiStatusResponse(
                "CareerTrack",
                "AVAILABLE",
                "v1"
        );

        Assertions.assertEquals("v1", response.apiVersion());
    }
}
