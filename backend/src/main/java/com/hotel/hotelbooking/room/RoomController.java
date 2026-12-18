

package com.hotel.hotelbooking.room;

import com.hotel.hotelbooking.hotel.Hotel;
import com.hotel.hotelbooking.hotel.HotelRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;

    public RoomController(RoomRepository roomRepository,
                          HotelRepository hotelRepository) {
        this.roomRepository = roomRepository;
        this.hotelRepository = hotelRepository;
    }

    // Get all rooms
    @GetMapping
    public List<Room> getAll() {
        return roomRepository.findAll();
    }

    // Get rooms by hotel ID
    @GetMapping("/hotel/{hotelId}")
    public List<Room> getRoomsByHotel(@PathVariable Long hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }


    @PostMapping
    public Room add(@RequestBody Room room,
                    @RequestParam Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        room.setHotel(hotel);
        return roomRepository.save(room);
    }

    // Update a room
    @PutMapping("/{id}")
    public Room update(@PathVariable Long id,
                       @RequestBody Room data) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        room.setRoomNumber(data.getRoomNumber());
        room.setType(data.getType());
        room.setPrice(data.getPrice());
        room.setAvailable(data.isAvailable());

        return roomRepository.save(room);
    }

    // Delete a room
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        roomRepository.deleteById(id);
    }
}

