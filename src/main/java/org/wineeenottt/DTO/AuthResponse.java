package org.wineeenottt.DTO;

import lombok.Builder;

@Builder
public record AuthResponse(
        String token,
        Long userId,
        String username,
        String message
) {
}
