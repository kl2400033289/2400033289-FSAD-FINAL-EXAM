package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Booking;
import com.klu.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository repo;

    // Add Booking
    public Booking addBooking(Booking booking) {
        return repo.save(booking);
    }

    // Delete Booking
    public String deleteBooking(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Booking Deleted Successfully";
        } else {
            return "Booking Not Found";
        }
    }
}