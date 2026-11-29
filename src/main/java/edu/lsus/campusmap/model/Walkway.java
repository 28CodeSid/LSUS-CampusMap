package edu.lsus.campusmap.model;

import java.util.Objects;

public record Walkway(Place first, Place second, int meters, boolean modeledCovered) {
    public Walkway {
        Objects.requireNonNull(first);
        Objects.requireNonNull(second);
        if (first == second || meters <= 0) {
            throw new IllegalArgumentException("A walkway needs distinct endpoints and positive length.");
        }
    }

    public Place otherEnd(Place endpoint) {
        if (endpoint == first) {
            return second;
        }
        if (endpoint == second) {
            return first;
        }
        throw new IllegalArgumentException("Place is outside this walkway.");
    }
}
