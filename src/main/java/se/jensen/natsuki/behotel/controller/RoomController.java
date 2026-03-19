package se.jensen.natsuki.behotel.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.jensen.natsuki.behotel.dto.AvailabilityResponseDto;
import se.jensen.natsuki.behotel.dto.RoomRequestDto;
import se.jensen.natsuki.behotel.dto.RoomResponseDto;
import se.jensen.natsuki.behotel.model.Room;
import se.jensen.natsuki.behotel.service.BookingService;
import se.jensen.natsuki.behotel.service.RoomService;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/room")
public class RoomController {
    private final RoomService roomService;
    private final BookingService bookingService;

    public RoomController(RoomService roomService, BookingService bookingService) {
        this.roomService = roomService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public ResponseEntity<List<RoomResponseDto>> getAllRooms() {
        List<RoomResponseDto> rooms = roomService.getRooms();
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{roomId}")
    public ResponseEntity<RoomResponseDto> getRoomById(@PathVariable Long roomId) {
        RoomResponseDto response = roomService.findRoomById(roomId);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<RoomResponseDto> createRoom(@RequestBody RoomRequestDto request) {
        RoomResponseDto response = roomService.createRoom(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{roomId}")
    public ResponseEntity<RoomResponseDto> updateRoom(@PathVariable Long roomId, @RequestBody RoomRequestDto request) {
        RoomResponseDto response = roomService.updateRoom(roomId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{roomId}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long roomId) {
        roomService.deleteRoom(roomId);
        return ResponseEntity.noContent().build();
    }

    //    @GetMapping("/{roomId}/availability")
//    public ResponseEntity<List<AvailabilityResponseDto>> getAvailableDays(@PathVariable Long roomId, @RequestParam YearMonth month) {
//        List<AvailabilityResponseDto> availableRooms = bookingService.findAvailableDays(roomId, month);
//        return ResponseEntity.ok(availableRooms);
//    }
    @GetMapping("/{roomId}/availability")
    public ResponseEntity<List<AvailabilityResponseDto>> getAvailableDays(@PathVariable Long roomId, @RequestParam String month) {
        try {
            YearMonth yearMonth = YearMonth.parse(month);
            List<AvailabilityResponseDto> availableRooms = bookingService.findAvailableDays(roomId, yearMonth);
            return ResponseEntity.ok(availableRooms);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest()
                    .body(Collections.emptyList());
        }
    }
}
