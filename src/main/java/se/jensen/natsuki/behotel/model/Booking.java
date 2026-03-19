package se.jensen.natsuki.behotel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import se.jensen.natsuki.behotel.enums.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "hotel_booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @Column(name = "checked_in_date")
    private LocalDate checkedInDate;

    @Column(name = "checked_out_date")
    private LocalDate checkedOutDate;

    @Column(name = "guest_first_name", nullable = false)
    private String guestFirstName;

    @Column(name = "guest_last_name", nullable = false)
    private String guestLastName;

    @Column(name = "guest_telephone_number", nullable = false)
    private String guestTelephoneNumber;

    @Column(name = "guest_email", nullable = false)
    @Email
    private String guestEmail;

    @Column(name = "guest_count", nullable = false)
    @Min(1)
    private Integer guestCount;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private Status.BookingStatus status = Status.BookingStatus.BOOKED;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Booking() {
    }

    public Booking(LocalDate checkedInDate, LocalDate checkedOutDate, String guestFirstName, String guestLastName, String guestTelephoneNumber, String guestEmail, Integer guestCount, Status.BookingStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.checkedInDate = checkedInDate;
        this.checkedOutDate = checkedOutDate;
        this.guestFirstName = guestFirstName;
        this.guestLastName = guestLastName;
        this.guestTelephoneNumber = guestTelephoneNumber;
        this.guestEmail = guestEmail;
        this.guestCount = guestCount;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Booking(LocalDate checkedInDate, LocalDate checkedOutDate, Integer guestCount, Status.BookingStatus status) {
        this.checkedInDate = checkedInDate;
        this.checkedOutDate = checkedOutDate;
        this.guestCount = guestCount;
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public LocalDate getCheckedInDate() {
        return checkedInDate;
    }

    public void setCheckedInDate(LocalDate checkedInDate) {
        this.checkedInDate = checkedInDate;
    }

    public LocalDate getCheckedOutDate() {
        return checkedOutDate;
    }

    public void setCheckedOutDate(LocalDate checkedOutDate) {
        this.checkedOutDate = checkedOutDate;
    }

    public String getGuestFirstName() {
        return guestFirstName;
    }

    public void setGuestFirstName(String guestFirstName) {
        this.guestFirstName = guestFirstName;
    }

    public String getGuestLastName() {
        return guestLastName;
    }

    public void setGuestLastName(String guestLastName) {
        this.guestLastName = guestLastName;
    }

    public String getGuestTelephoneNumber() {
        return guestTelephoneNumber;
    }

    public void setGuestTelephoneNumber(String guestTelephoneNumber) {
        this.guestTelephoneNumber = guestTelephoneNumber;
    }

    public String getGuestEmail() {
        return guestEmail;
    }

    public void setGuestEmail(String guestEmail) {
        this.guestEmail = guestEmail;
    }

    public Integer getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(Integer guestCount) {
        this.guestCount = guestCount;
    }

    public Status.BookingStatus getStatus() {
        return status;
    }

    public void setStatus(Status.BookingStatus status) {
        this.status = status;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }


}
