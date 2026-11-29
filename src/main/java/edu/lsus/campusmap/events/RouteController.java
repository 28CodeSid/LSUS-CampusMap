package edu.lsus.campusmap.events;

import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.routing.RouteFinder;
import edu.lsus.campusmap.routing.RouteStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class RouteController {
    private final RouteFinder finder;
    private final List<RouteObserver> observers = new ArrayList<>();

    public RouteController(RouteFinder finder) {
        this.finder = Objects.requireNonNull(finder);
    }

    public void subscribe(RouteObserver observer) {
        Objects.requireNonNull(observer);
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(RouteObserver observer) {
        observers.remove(observer);
    }

    public RouteChange plan(Place start, Place destination, String policyName, RouteStrategy strategy) {
        RouteChange result = new RouteChange(start, destination, policyName, finder.find(start, destination, strategy));
        for (RouteObserver observer : List.copyOf(observers)) {
            observer.onRouteChange(result);
        }
        return result;
    }
}
