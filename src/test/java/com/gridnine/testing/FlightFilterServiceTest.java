package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FlightFilterServiceTest {

    LocalDateTime start = LocalDateTime.of(2026, 1, 1, 10, 0);

    @Test
    void shouldApplySingleFilter() {
        Flight validFlight = FlightTestData.createFlight(
                start,
                start.plusHours(2)
        );

        Flight invalidFlight = FlightTestData.createFlight(
                start.plusHours(2),
                start
        );

        List<Flight> flights = new ArrayList<>();
        flights.add(validFlight);
        flights.add(invalidFlight);

        List<Flight> result = FlightFilterService.filterFlights(
                flights,
                new ValidSegmentDatesFilter()
        );

        assertEquals(List.of(validFlight), result);
    }

    @Test
    void shouldApplyMultipleFilters() {
        LocalDateTime now = LocalDateTime.now();
        Flight validFlight = FlightTestData.createFlight(
                now.plusHours(1),
                now.plusHours(2)
        );

        Flight pastFlight = FlightTestData.createFlight(
                now.minusHours(2),
                now.minusHours(1)
        );

        Flight invalidFlight = FlightTestData.createFlight(
                now.plusHours(2),
                now
        );

        List<Flight> flights = new ArrayList<>();
        flights.add(validFlight);
        flights.add(pastFlight);
        flights.add(invalidFlight);

        List<Flight> result = FlightFilterService.filterFlights(
                flights,
                new ValidSegmentDatesFilter(),
                new DepartureAfterNowFilter()
        );

        assertEquals(List.of(validFlight), result);
    }


}
