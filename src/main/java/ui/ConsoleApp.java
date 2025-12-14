package ui;

import model.Flight;
import model.Reservation;
import repository.FlightRepository;
import service.FlightService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {

    public static void main(String[] args) {

        FlightRepository repository = new FlightRepository();
        FlightService flightService = new FlightService(repository);

        seedData(repository);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Flight Reservation System ---");
            System.out.println("1. Search Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. View Reservations");
            System.out.println("4. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter destination: ");
                    String destination = scanner.nextLine();

                    List<Flight> flights =
                            flightService.searchFlights(destination, LocalDateTime.now());

                    if (flights.isEmpty()) {
                        System.out.println("No flights found.");
                    } else {
                        flights.forEach(System.out::println);
                    }
                }
                case 2 -> {
                    System.out.print("Enter customer name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter flight number: ");
                    String flightNumber = scanner.nextLine();

                    Flight flight = repository.getFlights()
                            .stream()
                            .filter(f -> f.getFlightNumber().equalsIgnoreCase(flightNumber))
                            .findFirst()
                            .orElse(null);

                    if (flight == null) {
                        System.out.println("Flight not found");
                        break;
                    }

                    System.out.print("Enter seats to book: ");
                    int seats = scanner.nextInt();

                    try {
                        Reservation reservation =
                                flightService.bookFlight(name, flight, seats);
                        System.out.println("Booked successfully: " + reservation);
                    } catch (Exception e) {
                        System.out.println("Booking failed: " + e.getMessage());
                    }
                }
                case 3 -> {
                    flightService.getAllReservations()
                            .forEach(System.out::println);
                }
                case 4 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void seedData(FlightRepository repository) {

        repository.addFlight(new Flight(
                "AA101", "New York",
                LocalDateTime.now().plusHours(2), 20));

        repository.addFlight(new Flight(
                "UA202", "Chicago",
                LocalDateTime.now().plusHours(3), 15));

        repository.addFlight(new Flight(
                "DL303", "Los Angeles",
                LocalDateTime.now().plusHours(5), 25));

        repository.addFlight(new Flight(
                "SW404", "San Francisco",
                LocalDateTime.now().plusHours(6), 18));

        repository.addFlight(new Flight(
                "AA505", "Seattle",
                LocalDateTime.now().plusHours(4), 12));

        repository.addFlight(new Flight(
                "UA606", "Dallas",
                LocalDateTime.now().plusHours(3), 10));

        repository.addFlight(new Flight(
                "DL707", "Atlanta",
                LocalDateTime.now().plusHours(2), 30));

        repository.addFlight(new Flight(
                "SW808", "Las Vegas",
                LocalDateTime.now().plusHours(4), 22));

        repository.addFlight(new Flight(
                "AA909", "Miami",
                LocalDateTime.now().plusHours(5), 16));

        repository.addFlight(new Flight(
                "UA010", "Boston",
                LocalDateTime.now().plusHours(3), 14));

        repository.addFlight(new Flight(
                "DL111", "Washington DC",
                LocalDateTime.now().plusHours(2), 19));

        repository.addFlight(new Flight(
                "SW212", "Denver",
                LocalDateTime.now().plusHours(4), 21));

        repository.addFlight(new Flight(
                "AA313", "Phoenix",
                LocalDateTime.now().plusHours(5), 17));

        repository.addFlight(new Flight(
                "UA414", "Houston",
                LocalDateTime.now().plusHours(3), 20));

        repository.addFlight(new Flight(
                "DL515", "San Diego",
                LocalDateTime.now().plusHours(6), 13));
    }
}