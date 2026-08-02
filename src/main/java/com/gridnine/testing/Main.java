package com.gridnine.testing;

import java.util.List;

/**
 * Demonstrates flight filtering using the sample flight data.
 */
public class Main {
    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();
        System.out.println("Исходный список перелетов");
        printFlights(flights);

        System.out.println("1.Исключены вылеты до текущего момента");
        List<Flight> filteredFlights = FlightFilterService.filterFlights(flights, new DepartureAfterNowFilter());
        printFlights(filteredFlights);

        System.out.println("2.Исключены сегменты с прилётом раньше вылета");
        filteredFlights = FlightFilterService.filterFlights(flights, new ValidSegmentDatesFilter());
        printFlights(filteredFlights);

        System.out.println("3.Исключены перелёты, у которых общее время на земле более двух часов");
        filteredFlights = FlightFilterService.filterFlights(flights, new GroundTimeFilter());
        printFlights(filteredFlights);
    }

     private static void printFlights(List<Flight> flights) {
        for (Flight flight : flights) {
            System.out.println(flight);
        }
         System.out.println();
    }


}
