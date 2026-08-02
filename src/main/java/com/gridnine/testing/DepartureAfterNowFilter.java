package com.gridnine.testing;

import java.time.LocalDateTime;

/**
 * Filters out flights that depart before the current time.
 */
public class DepartureAfterNowFilter implements FlightFilter {
    @Override
    public boolean test(Flight flight){
        return !flight.getSegments().get(0).getDepartureDate()
                .isBefore(LocalDateTime.now());
    }

}
