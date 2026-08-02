package com.gridnine.testing;


import java.util.Arrays;
import java.util.List;

/**
 * Applies one or more filtering rules to flights.
 */
public class FlightFilterService {
    public static List<Flight> filterFlights(
            List<Flight> flights,
            FlightFilter... flightFilters) {
        return flights.stream()
                .filter(flight ->
                        Arrays.stream(flightFilters)
                                .allMatch(filter -> filter.test(flight))
                )
                .toList();
    }
}
