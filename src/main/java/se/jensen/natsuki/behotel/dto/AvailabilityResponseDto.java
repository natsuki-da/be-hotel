package se.jensen.natsuki.behotel.controller;

import java.time.LocalDateTime;

public record AvailabilityResponseDto(LocalDateTime date, boolean available, boolean checkedInAllowed,
                                      boolean checkedOutAllowed) {
}
