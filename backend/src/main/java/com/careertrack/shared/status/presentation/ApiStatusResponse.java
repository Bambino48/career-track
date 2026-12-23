package com.careertrack.shared.status.presentation;

/**
 * Public representation of the CareerTrack API availability status.
 *
 * @param application the public application name
 * @param status the current API availability status
 * @param apiVersion the public API contract version
 */
public record ApiStatusResponse(
        String application,
        String status,
        String apiVersion
        ) {

}
