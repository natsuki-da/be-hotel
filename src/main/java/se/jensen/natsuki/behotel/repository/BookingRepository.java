package se.jensen.natsuki.behotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jensen.natsuki.behotel.model.Booking;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Query("""
                 SELECT b
                 FROM Booking b
                 WHERE b.room.roomId = :roomId
                 AND b.checkedInDate < :end
                 AND b.checkedOutDate > :start
                 AND b.status <> 'CANCELLED' 
            """)
    List<Booking> findBookingsForRoom(
            @Param("roomId") Long roomId,
            @Param("start") LocalDate start,
            @Param("end") LocalDate end);
}
