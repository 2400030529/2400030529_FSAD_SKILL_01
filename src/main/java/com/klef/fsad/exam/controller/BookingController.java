package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;

@RestController
@RequestMapping("/booking")
public class BookingController
{

@Autowired
BookingRepository repo;

@PostMapping("/add")
public Booking addBooking(@RequestBody Booking b)
{
return repo.save(b);
}

@DeleteMapping("/delete/{id}")
public String deleteBooking(@PathVariable int id)
{
repo.deleteById(id);
return "Booking Deleted";
}

}