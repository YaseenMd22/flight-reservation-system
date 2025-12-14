package service;

import model.Flight;
import model.Reservation;
import repository.FlightRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    public List<Flight> searchFlights(String destination, LocalDateTime date) {
        return repository.getFlights()
                .stream()
                .filter(flight ->
                        flight.getDestination().equalsIgnoreCase(destination) &&
                                flight.getDepartureTime().toLocalDate().equals(date.toLocalDate()) &&
                                flight.getAvailableSeats() > 0
                )
                .collect(Collectors.toList());
    }

    public Reservation bookFlight(String customerName, Flight flight, int seats) {
        if (seats <= 0) {
            throw new IllegalArgumentException("Seats must be greater than zero");
        }

        if (flight.getAvailableSeats() < seats) {
            throw new IllegalStateException("Not enough seats available");
        }

        flight.reduceSeats(seats);

        Reservation reservation =
                new Reservation(customerName, flight, seats);

        repository.addReservation(reservation);
        return reservation;
    }

    public List<Reservation> getAllReservations() {
        return repository.getReservations();
    }
}