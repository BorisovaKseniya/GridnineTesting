package com.gridnine.testing;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FlightTestData {
    static Flight createFlight(LocalDateTime... dates) {
        if (dates.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Dates must be provided in departure-arrival pairs"
            );
        }

        List<Segment> segments = new ArrayList<>();

        for (int i = 0; i < dates.length; i += 2) {
            segments.add(new Segment(dates[i], dates[i + 1]));
        }

        return new Flight(segments);
    }
}
