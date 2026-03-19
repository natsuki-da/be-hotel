package se.jensen.natsuki.behotel.service;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import se.jensen.natsuki.behotel.dto.AvailabilityResponseDto;
import se.jensen.natsuki.behotel.dto.BookingRequestDto;
import se.jensen.natsuki.behotel.dto.BookingResponseDto;
import se.jensen.natsuki.behotel.enums.Status;
import se.jensen.natsuki.behotel.model.Booking;
import se.jensen.natsuki.behotel.model.Room;
import se.jensen.natsuki.behotel.repository.BookingRepository;
import se.jensen.natsuki.behotel.repository.RoomRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    //Get all bookings
    public List<BookingResponseDto> getBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        return bookings.stream().map(booking -> new BookingResponseDto(
                booking.getBookingId(),
                booking.getCheckedInDate(),
                booking.getCheckedOutDate(),
                booking.getGuestFirstName(),
                booking.getGuestLastName(),
                booking.getGuestTelephoneNumber(),
                booking.getGuestEmail(),
                booking.getGuestCount(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        )).toList();
    }

    //Get a booking by ID
    public BookingResponseDto findBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No booking with this ID was found."));
        return new BookingResponseDto(
                booking.getBookingId(),
                booking.getCheckedInDate(),
                booking.getCheckedOutDate(),
                booking.getGuestFirstName(),
                booking.getGuestLastName(),
                booking.getGuestTelephoneNumber(),
                booking.getGuestEmail(),
                booking.getGuestCount(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }

    //Create a new booking
    public BookingResponseDto createReservation(Long roomId, BookingRequestDto request) {
        Booking booking = new Booking(
                request.checkedInDate(),
                request.checkedOutDate(),
                request.guestCount(),
                request.status()
        );
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Not user with this ID was found."));
        booking.setRoom(room);
        Booking savedBooking = bookingRepository.save(booking);
        return new BookingResponseDto(
                savedBooking.getBookingId(),
                savedBooking.getCheckedInDate(),
                savedBooking.getCheckedOutDate(),
                savedBooking.getGuestFirstName(),
                savedBooking.getGuestLastName(),
                savedBooking.getGuestTelephoneNumber(),
                savedBooking.getGuestEmail(),
                savedBooking.getGuestCount(),
                savedBooking.getStatus(),
                savedBooking.getCreatedAt(),
                savedBooking.getUpdatedAt()
        );
    }

    //Update a booking, dirty-checking
    @Transactional
    public BookingResponseDto updateBooking(Long bookingId, BookingRequestDto request) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking with this ID cannot be found"));
        if (request.checkedInDate().isAfter(request.checkedOutDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Check-in date must be before check-out date");
        }
        booking.setCheckedInDate(request.checkedInDate());
        booking.setCheckedOutDate(request.checkedOutDate());
        booking.setGuestCount(request.guestCount());
        return new BookingResponseDto(
                booking.getBookingId(),
                booking.getCheckedInDate(),
                booking.getCheckedOutDate(),
                booking.getGuestFirstName(),
                booking.getGuestLastName(),
                booking.getGuestTelephoneNumber(),
                booking.getGuestEmail(),
                booking.getGuestCount(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }

    //Update-method: Cancel an existing booking
    @Transactional
    public BookingResponseDto cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking with this ID cannot be found"));
        if (booking.getStatus() == Status.BookingStatus.CHECKED_IN ||
                booking.getStatus() == Status.BookingStatus.CHECKED_OUT ||
                booking.getStatus() == Status.BookingStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot cancel this booking");
        }
        LocalDate cancelDeadline = booking.getCheckedInDate().minusWeeks(1);
        if (LocalDate.now().isAfter(cancelDeadline)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot cancel this booking within 1 week of check-in");
        }
        booking.setStatus(Status.BookingStatus.CANCELLED);
        return new BookingResponseDto(
                booking.getBookingId(),
                booking.getCheckedInDate(),
                booking.getCheckedOutDate(),
                booking.getGuestFirstName(),
                booking.getGuestLastName(),
                booking.getGuestTelephoneNumber(),
                booking.getGuestEmail(),
                booking.getGuestCount(),
                booking.getStatus(),
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }

    //Delete a booking
    public void deleteBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking with this ID cannot be found."));
        bookingRepository.delete(booking);
    }

    public List<AvailabilityResponseDto> findAvailableDays(Long roomId, YearMonth month) {
        LocalDate start = month.atDay(1);
        LocalDate end = month.atEndOfMonth();
        List<Booking> bookings = bookingRepository.findBookingsForRoom(roomId, start, end);
        List<AvailabilityResponseDto> availableDays = new ArrayList<>();
        LocalDate current = start;
        while (!current.isAfter(end)) {
            boolean available = true;
            for (Booking booking : bookings) {
                if (!current.isBefore(booking.getCheckedInDate()) &&
                        current.isBefore(booking.getCheckedOutDate())) {
                    available = false;
                    break;
                }
            }
            availableDays.add(new AvailabilityResponseDto(current, available));
            current = current.plusDays(1);
        }
        return availableDays;
    }

}
