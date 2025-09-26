package com.flightservice;

import java.util.ArrayList;
import java.util.List;

public class Flight {
    private String flightNumber;
    private String destination;
    private Airplane airplane;
    private List<Passenger> passengers;

    public Flight(String flightNumber, String destination, Airplane airplane) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.airplane = airplane;
        this.passengers = new ArrayList<>();
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public Airplane getAirplane() {
        return airplane;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public void addPassenger(Passenger passenger) {
        if (passengers.size() < airplane.getCapacity()) {
            passengers.add(passenger);
        } else {
            System.out.println("Cannot add passenger: Flight is full");
        }
    }

    @Override
    public String toString() {
        return "Flight{flightNumber='" + flightNumber + "', destination='" + destination + "', airplane=" + airplane + "}";
    }
}