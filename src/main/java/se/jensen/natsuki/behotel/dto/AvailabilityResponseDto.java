package se.jensen.natsuki.behotel.dto;

import java.time.LocalDate;

public record AvailabilityResponseDto(LocalDate date, boolean available) {
}


//public record AvailabilityResponseDto(LocalDate date, boolean available, boolean checkedInAllowed,
//                                      boolean checkedOutAllowed) {
//}