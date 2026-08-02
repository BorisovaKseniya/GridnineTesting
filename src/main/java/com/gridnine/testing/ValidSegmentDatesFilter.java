package com.gridnine.testing;

public class ValidSegmentDatesFilter implements FlightFilter {
    public boolean test(Flight flight){
        return flight.getSegments().stream()
                .noneMatch(segment ->
                        segment.getArrivalDate()
                                .isBefore(segment.getDepartureDate())
                );
    }
}
