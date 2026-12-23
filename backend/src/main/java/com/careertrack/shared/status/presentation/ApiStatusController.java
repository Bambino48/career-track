package com.careertrack.shared.status.presentation;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes the public CareerTrack API availability endpoint.
 */
@RestController
@RequestMapping("/api/v1")
public class ApiStatusController {

    private static final String APPLICATION_NAME = "CareerTrack";
    private static final String API_STATUS = "AVAILABLE";
    private static final String API_VERSION = "v1";

    /**
     * Returns the public availability status of the API.
     *
     * @return the API availability response
     */
    @GetMapping(
            value = "/status",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ApiStatusResponse getStatus() {
        return new ApiStatusResponse(
                APPLICATION_NAME,
                API_STATUS,
                API_VERSION
        );
    }
}
