package com.flightservice;

public class Main {
    public static void main(String[] args) {
        // Создаём самолёты
        Airplane plane1 = new Airplane("Boeing 737", 150);
        Airplane plane2 = new Airplane("Airbus A320", 180);

        // Создаём рейсы
        Flight flight1 = new Flight("FL123", "Moscow", plane1);
        Flight flight2 = new Flight("FL456", "London", plane2);
        Flight flight3 = new Flight("FL789", "Moscow", plane1);

        // Добавляем пассажиров
        flight1.addPassenger(new Passenger("Alice", 25));
        flight1.addPassenger(new Passenger("Bob", 40));
        flight1.addPassenger(new Passenger("Charlie", 17));
        flight2.addPassenger(new Passenger("Dave", 30));

        // Создаём сервис
        FlightService service = new FlightService();
        service.addFlight(flight1);
        service.addFlight(flight2);
        service.addFlight(flight3);

        // Поиск рейсов по пункту назначения
        System.out.println("Flights to Moscow:");
        service.findFlightsByDestination("Moscow").forEach(System.out::println);

        // Фильтрация пассажиров по возрасту (например, от 18 до 35 лет)
        System.out.println("\nPassengers aged 18-35 on flight FL123:");
        service.filterPassengersByAge(flight1, 18, 35).forEach(System.out::println);
    }
}