package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidSegmentDatesFilterTest {

    private final FlightFilter filter = new ValidSegmentDatesFilter();
    LocalDateTime start = LocalDateTime.of(2026, 1, 1, 10, 0);

    @Test
    void shouldAcceptValidSegmentDates() {
        Flight flight = FlightTestData.createFlight(
                start.plusHours(1),
                start.plusHours(2),
                start.plusHours(3),
                start.plusHours(5)
                );
        assertTrue(filter.test(flight));
    }

    @Test
    void shouldRejectInvalidSegmentDates() {
        Flight flight = FlightTestData.createFlight(
                start.plusHours(1),
                start.plusHours(2),
                start.plusHours(5),
                start.plusHours(3),
                start.plusHours(5),
                start.plusHours(6)
        );
        assertFalse(filter.test(flight));
    }
}
