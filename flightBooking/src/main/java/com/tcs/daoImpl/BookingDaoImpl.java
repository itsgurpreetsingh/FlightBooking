package com.tcs.daoImpl;

import java.time.LocalDate;
import java.util.List;

import com.tcs.dao.BookingDao;
import com.tcs.model.Booking;

public class BookingDaoImpl implements BookingDao {

	@Override
	public void createBooking(Booking booking) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Booking getBookingById(long bookingId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateBookingStatus(long bookingId, String Status) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Booking> getBookingByCustomer(long customerId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Booking> getBookingByFlight(String flightId, LocalDate travelDate) {
		// TODO Auto-generated method stub
		return null;
	}

}
