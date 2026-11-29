package edu.lsus.campusmap.routing;

import edu.lsus.campusmap.model.Walkway;

@FunctionalInterface
public interface RouteStrategy {
    /** Returns a positive cost. The route finder minimizes the sum of link costs. */
    long cost(Walkway walkway);
}
