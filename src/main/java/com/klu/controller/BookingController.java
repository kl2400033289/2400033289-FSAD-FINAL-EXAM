package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Booking;
import com.klu.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService service;

    // POST → Add Booking
    @PostMapping("/add")
    public Booking addBooking(@RequestBody Booking booking) {
        return service.addBooking(booking);
    }

    // DELETE → Delete Booking
    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id) {
        return service.deleteBooking(id);
    }
}