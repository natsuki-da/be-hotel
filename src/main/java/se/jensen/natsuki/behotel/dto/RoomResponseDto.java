package se.jensen.natsuki.behotel.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RoomResponseDto(
        Long roomId,
        String roomNumber,
        String type,
        BigDecimal pricePerNight,
        int capacity,
        String description,
        String imageUrl,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
