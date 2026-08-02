package com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalUnit;

public class GroundtTimeFilter implements FlightFilter{

    @Override
    public boolean test(Flight flight){
        Duration totalGroundTime = Duration.ZERO;
         for(int i = 0; i < flight.getSegments().size()-1; i++){
             LocalDateTime arrival =
                     flight.getSegments().get(i).getArrivalDate();

             LocalDateTime nextDeparture =
                     flight.getSegments().get(i + 1).getDepartureDate();

             totalGroundTime = totalGroundTime.plus(
                     Duration.between(arrival, nextDeparture)
             );

             if (totalGroundTime.compareTo(Duration.ofHours(2)) > 0) {
                 return false;
             }
         }
         return true;
    }
}
