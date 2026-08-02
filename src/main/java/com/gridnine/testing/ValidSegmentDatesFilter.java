package com.gridnine.testing;

/**
 * Filters out flights containing segments with invalid departure and arrival dates.
 */
public class ValidSegmentDatesFilter implements FlightFilter {
    @Override
    public boolean test(Flight flight){
        return flight.getSegments().stream()
                .noneMatch(segment ->
                        segment.getArrivalDate()
                                .isBefore(segment.getDepartureDate())
                );
    }
}
