package org.wineeenottt.DTO;

import lombok.Builder;

@Builder
public record ErrorResponse(
        String error,
        String message,
        Long timestamp
) {
}
