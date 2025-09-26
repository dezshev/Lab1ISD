package com.flightservice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FlightServiceFlightService {
    private List<Flight> flights;

    public FlightService() {
        this.flights = new ArrayList<>();
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    // Поиск рейсов по пункту назначения
    public List<Flight> findFlightsByDestination(String destination) {
        return flights.stream()
                .filter(flight -> flight.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    // Фильтрация пассажиров по возрасту
    public List<Passenger> filterPassengersByAge(Flight flight, int minAge, int maxAge) {
        return flight.getPassengers().stream()
                .filter(passenger -> passenger.getAge() >= minAge && passenger.getAge() <= maxAge)
                .collect(Collectors.toList());
    }
}