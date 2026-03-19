package se.jensen.natsuki.behotel.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import se.jensen.natsuki.behotel.dto.AvailabilityResponseDto;
import se.jensen.natsuki.behotel.dto.RoomRequestDto;
import se.jensen.natsuki.behotel.dto.RoomResponseDto;
import se.jensen.natsuki.behotel.model.Room;
import se.jensen.natsuki.behotel.repository.RoomRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    //Get all rooms
    public List<RoomResponseDto> getRooms() {
        List<Room> rooms = roomRepository.findAll();
        return rooms.stream().map(room -> new RoomResponseDto(
                room.getRoomId(),
                room.getRoomNumber(),
                room.getType(),
                room.getPricePerNight(),
                room.getCapacity(),
                room.getDescription(),
                room.getImageUrl(),
                room.getCreatedAt(),
                room.getUpdatedAt()
        )).toList();
    }

    //Find a room by roomId
    public RoomResponseDto findRoomById(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No room with this ID was found."));
        return new RoomResponseDto(room.getRoomId(), room.getRoomNumber(), room.getType(), room.getPricePerNight(), room.getCapacity(), room.getDescription(),
                room.getImageUrl(), room.getCreatedAt(), room.getUpdatedAt());
    }

    //Create a new room
    public RoomResponseDto createRoom(RoomRequestDto request) {
        Room room = new Room(
                request.roomNumber(),
                request.type(),
                request.pricePerNight(),
                request.capacity(),
                request.description(),
                request.imageUrl()
        );
        Room savedRoom = roomRepository.save(room);
        return new RoomResponseDto(
                savedRoom.getRoomId(),
                savedRoom.getRoomNumber(),
                savedRoom.getType(),
                savedRoom.getPricePerNight(),
                savedRoom.getCapacity(),
                savedRoom.getDescription(),
                savedRoom.getImageUrl(),
                savedRoom.getCreatedAt(),
                savedRoom.getUpdatedAt()
        );
    }

    //Update an existing room
    public RoomResponseDto updateRoom(Long roomId, RoomRequestDto request) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No room with this ID was found."));
        room.setRoomNumber(request.roomNumber());
        room.setType(request.type());
        room.setPricePerNight(request.pricePerNight());
        room.setCapacity(request.capacity());
        room.setDescription(request.description());
        room.setImageUrl(request.imageUrl());
        Room updatedRoom = roomRepository.save(room);
        return new RoomResponseDto(
                updatedRoom.getRoomId(),
                updatedRoom.getRoomNumber(),
                updatedRoom.getType(),
                updatedRoom.getPricePerNight(),
                updatedRoom.getCapacity(),
                updatedRoom.getDescription(),
                updatedRoom.getImageUrl(),
                updatedRoom.getCreatedAt(),
                updatedRoom.getUpdatedAt()
        );
    }

    //Delete a room
    public void deleteRoom(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No room with this ID was found."));
        roomRepository.delete(room);
    }


}
