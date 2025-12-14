package repository;

import model.Flight;
import model.Reservation;

import java.util.ArrayList;
import java.util.List;

public class FlightRepository {

    private final List<Flight> flights = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public List<Flight> getFlights() {
        return flights;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }
}