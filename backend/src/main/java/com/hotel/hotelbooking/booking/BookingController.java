
package com.hotel.hotelbooking.booking;

import com.hotel.hotelbooking.room.Room;
import com.hotel.hotelbooking.room.RoomRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingController(BookingRepository bookingRepository,
                             RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    @GetMapping
    public List<Booking> getAll() {
        return bookingRepository.findAll();
    }

    @GetMapping("/{id}")
    public Booking getById(@PathVariable Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    private void checkBookingDates(Long roomId,
                                   LocalDate checkIn,
                                   LocalDate checkOut,
                                   Long bookingId) {

        if (checkIn == null || checkOut == null ||
                !checkOut.isAfter(checkIn)) {
            throw new RuntimeException("Invalid booking dates");
        }

        long overlappingBookings =
                bookingRepository.countOverlappingBookings(
                        roomId, checkIn, checkOut, bookingId);

        if (overlappingBookings > 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Room is already booked during these dates"
            );
        }
    }

    @PostMapping
    @Transactional
    public Booking add(@RequestBody Booking booking,
                       @RequestParam Long roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        checkBookingDates(
                roomId,
                booking.getCheckIn(),
                booking.getCheckOut(),
                null
        );

        long days = ChronoUnit.DAYS.between(
                booking.getCheckIn(),
                booking.getCheckOut()
        );

        BigDecimal total = room.getPrice().multiply(
                BigDecimal.valueOf(days)
        );

        booking.setRoom(room);
        booking.setTotalPrice(total);

        return bookingRepository.save(booking);
    }

    @PutMapping("/{id}")
    @Transactional
    public Booking update(@PathVariable Long id,
                          @RequestBody Booking newBooking) {

        Booking oldBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Long roomId = oldBooking.getRoom().getId();

        checkBookingDates(
                roomId,
                newBooking.getCheckIn(),
                newBooking.getCheckOut(),
                id
        );

        long days = ChronoUnit.DAYS.between(
                newBooking.getCheckIn(),
                newBooking.getCheckOut()
        );

        BigDecimal total = oldBooking.getRoom().getPrice().multiply(
                BigDecimal.valueOf(days)
        );

        oldBooking.setCustomerName(newBooking.getCustomerName());
        oldBooking.setCheckIn(newBooking.getCheckIn());
        oldBooking.setCheckOut(newBooking.getCheckOut());
        oldBooking.setTotalPrice(total);

        return bookingRepository.save(oldBooking);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public String delete(@PathVariable Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        bookingRepository.delete(booking);

        return "Booking deleted successfully";
    }
}




