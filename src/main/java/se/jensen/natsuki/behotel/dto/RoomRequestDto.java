package se.jensen.natsuki.behotel.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record RoomRequestDto(
        @NotBlank(message = "Room number cannot be empty")
        String roomNumber,

        @NotBlank
        String type,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal pricePerNight,

        @Positive
        int capacity,

        String description,
        String imageUrl
) {
}
