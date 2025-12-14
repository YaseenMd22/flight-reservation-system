package service;

import model.Flight;
import repository.FlightRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.FlightService;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class FlightServiceTest {

    private FlightService flightService;
    private Flight flight;

    @BeforeEach
    void setup() {
        FlightRepository repository = new FlightRepository();
        flightService = new FlightService(repository);

        flight = new Flight(
                "AI999", "Dallas",
                LocalDateTime.now(), 5);

        repository.addFlight(flight);
    }

    @Test
    void shouldBookFlightSuccessfully() {
        flightService.bookFlight("Yaseen", flight, 2);
        assertEquals(3, flight.getAvailableSeats());
    }

    @Test
    void shouldFailWhenSeatsAreInsufficient() {
        assertThrows(IllegalStateException.class,
                () -> flightService.bookFlight("Yaseen", flight, 10));
    }

    @Test
    void shouldReturnFlightsForDestination() {
        assertEquals(1,
                flightService.searchFlights("Dallas", LocalDateTime.now()).size());
    }
}