package se.jensen.natsuki.behotel.mapper;

import org.springframework.stereotype.Component;
import se.jensen.natsuki.behotel.dto.RoomRequestDto;
import se.jensen.natsuki.behotel.dto.RoomResponseDto;
import se.jensen.natsuki.behotel.model.Room;

@Component
public class RoomMapper {
    public Room fromDto(RoomRequestDto request) {
        Room room = new Room();
        return room;
    }

    ;

    public RoomResponseDto toDto(Room room) {
        RoomResponseDto dto = new RoomResponseDto(
                room.getRoomId(),
                room.getRoomNumber(),
                room.getType(),
                room.getPricePerNight(),
                room.getCapacity(),
                room.getDescription(),
                room.getImageUrl(),
                room.getCreatedAt(),
                room.getUpdatedAt()
        );
        return dto;
    }

}
