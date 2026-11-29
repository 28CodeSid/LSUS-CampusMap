package edu.lsus.campusmap.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public record Route(Place start, List<Walkway> legs) {
    public Route {
        Objects.requireNonNull(start);
        legs = List.copyOf(legs);
        Place place = start;
        for (Walkway leg : legs) {
            place = leg.otherEnd(place);
        }
    }

    public List<Place> stops() {
        List<Place> stops = new ArrayList<>();
        Place place = start;
        stops.add(place);
        for (Walkway leg : legs) {
            place = leg.otherEnd(place);
            stops.add(place);
        }
        return List.copyOf(stops);
    }

    public long totalMeters() {
        return legs.stream().mapToLong(Walkway::meters).sum();
    }

    public long coveredMeters() {
        return legs.stream().filter(Walkway::modeledCovered).mapToLong(Walkway::meters).sum();
    }
}
