package com.securityparking.api.dto;

import java.time.OffsetDateTime;

public record StandardErrorDTO(
    OffsetDateTime timestamp,
    int status,
    String error,
    String message,
    String path
) {
    public static StandardErrorDTO of(int status, String error, String message, String path) {
        return new StandardErrorDTO(
            OffsetDateTime.now(),
            status,
            error,
            message,
            path
        );
    }
}