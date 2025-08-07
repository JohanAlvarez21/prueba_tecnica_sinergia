package com.empresa.gestionLogistica.infrastructure.handler.dto;

public record ErrorResponse(
        String mensaje,
        int codigo
) {
}
