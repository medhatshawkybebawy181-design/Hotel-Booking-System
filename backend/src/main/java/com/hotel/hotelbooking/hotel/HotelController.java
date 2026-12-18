
package com.hotel.hotelbooking.hotel;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:51982")
@RestController
@RequestMapping("/api/hotels")
public class HotelController {

 private final HotelRepository repository;

 public HotelController(HotelRepository repository) {
  this.repository = repository;
 }

 @GetMapping
 public List<Hotel> getAll() {
  return repository.findAll();
 }

 @GetMapping("/{id}")
 public Hotel getById(@PathVariable Long id) {
  return repository.findById(id)
          .orElseThrow(() -> new RuntimeException("Hotel not found"));
 }

 @PostMapping
 public Hotel add(@RequestBody Hotel hotel) {
  return repository.save(hotel);
 }

 @PutMapping("/{id}")
 public Hotel update(@PathVariable Long id, @RequestBody Hotel data) {
  Hotel hotel = repository.findById(id)
          .orElseThrow(() -> new RuntimeException("Hotel not found"));

  hotel.setName(data.getName());
  hotel.setCity(data.getCity());
  hotel.setAddress(data.getAddress());
  hotel.setDescription(data.getDescription());

  return repository.save(hotel);
 }

 @DeleteMapping("/{id}")
 public void delete(@PathVariable Long id) {
  repository.deleteById(id);
 }
}

