package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GroundTimeFilterTest {

    private final FlightFilter filter = new GroundTimeFilter();
    LocalDateTime start = LocalDateTime.of(2026, 1, 1, 10, 0);


    @Test
    void  shouldAcceptFlightWithGroundTimeLessThanTwoHours() {
        Flight flight = FlightTestData.createFlight(
                start,
                start.plusHours(1),
                start.plusHours(2),
                start.plusHours(5)
                );

        assertTrue(filter.test(flight));
    }
    @Test
    void shouldAcceptFlightWithExactlyTwoHoursGroundTime() {
        Flight flight = FlightTestData.createFlight(
                start,
                start.plusHours(1),
                start.plusHours(3),
                start.plusHours(5)
        );

        assertTrue(filter.test(flight));
    }
    @Test
    void shouldRejectFlightWithGroundTimeMoreThanTwoHours() {
        Flight flight = FlightTestData.createFlight(
                start,
                start.plusHours(1),
                start.plusHours(2),
                start.plusHours(5),
                start.plusHours(7),
                start.plusHours(8)
        );

        assertFalse(filter.test(flight));
    }
}
