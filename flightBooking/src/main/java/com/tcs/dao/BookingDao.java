package com.tcs.dao;

import java.time.LocalDate;
import java.util.List;

import com.tcs.model.Booking;

public interface BookingDao {
	void createBooking(Booking booking);

	Booking getBookingById(long bookingId);

	void updateBookingStatus(long bookingId, String Status);

	List<Booking> getBookingByCustomer(long customerId);

	List<Booking> getBookingByFlight(String flightId, LocalDate travelDate);
}
