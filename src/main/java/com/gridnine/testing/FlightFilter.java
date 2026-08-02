package com.gridnine.testing;

/**
 * Defines a rule for filtering flights.
 */
public interface FlightFilter {
    boolean test(Flight flight);
}
