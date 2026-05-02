package com.klef.fsad.exam.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.Repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository repository;

    // Add Booking
    public Booking addBooking(Booking booking) {
        if (booking.getBookingId() == null) {
            throw new RuntimeException("Booking ID must not be null");
        }
        return repository.save(booking);
    }

    // Delete Booking
    public String deleteBooking(Long id) {
        repository.deleteById(id);
        return "Booking Deleted Successfully";
    }
}