package com.tcs.dao;

import java.time.LocalDate;
import java.util.List;

import com.tcs.model.Flight;

public interface FlightDao {
	void addFlight(Flight flight);

	void updateAvailableSeats(String flightId, int seats);

	Flight getFlightById(String flightId);

	List<Flight> searchFlights(String source, String destination, LocalDate date);

}
