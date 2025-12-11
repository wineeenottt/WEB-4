package org.wineeenottt.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record PointResponse(
        Long id,
        BigDecimal x,
        BigDecimal y,
        BigDecimal r,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime nowTime,
        Long execTime,
        Boolean result
) {
}
