package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DepartureAfterNowFilterTest {

    private final FlightFilter filter = new DepartureAfterNowFilter();

    @Test
    void shouldAcceptFlightDepartingInFuture() {
        LocalDateTime now = LocalDateTime.now();

        Flight flight = FlightTestData.createFlight(
                now.plusHours(1),
                now.plusHours(2)
        );

        assertTrue(filter.test(flight));
    }

    @Test
    void shouldRejectFlightDepartingInPast() {
        LocalDateTime now = LocalDateTime.now();

        Flight flight = FlightTestData.createFlight(
                now.minusHours(2),
                now.minusHours(1)
        );

        assertFalse(filter.test(flight));
    }
}