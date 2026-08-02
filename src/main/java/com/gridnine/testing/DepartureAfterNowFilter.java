package com.gridnine.testing;

import java.time.LocalDateTime;

public class DepartureAfterNowFilter implements FlightFilter {

    public boolean test(Flight flight){
        return flight.getSegments().get(0).getDepartureDate()
                .isAfter(LocalDateTime.now());
    }

}
