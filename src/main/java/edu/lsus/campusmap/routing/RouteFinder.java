package edu.lsus.campusmap.routing;

import edu.lsus.campusmap.model.CampusGraph;
import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.model.Route;
import edu.lsus.campusmap.model.Walkway;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.PriorityQueue;

public final class RouteFinder {
    private final CampusGraph graph;

    public RouteFinder(CampusGraph graph) {
        this.graph = Objects.requireNonNull(graph);
    }

    public Optional<Route> find(Place start, Place destination, RouteStrategy strategy) {
        Objects.requireNonNull(start);
        Objects.requireNonNull(destination);
        Objects.requireNonNull(strategy);
        Map<Place, Long> costs = new EnumMap<>(Place.class);
        Map<Place, Walkway> previous = new EnumMap<>(Place.class);
        PriorityQueue<Visit> pending = new PriorityQueue<>(Comparator
                .comparingLong(Visit::cost).thenComparing(Visit::place));
        costs.put(start, 0L);
        pending.add(new Visit(start, 0));

        while (!pending.isEmpty()) {
            Visit visit = pending.remove();
            if (visit.cost() != costs.get(visit.place())) {
                continue;
            }
            if (visit.place() == destination) {
                return Optional.of(reconstruct(start, destination, previous));
            }
            for (Walkway edge : graph.neighbors(visit.place())) {
                long cost = strategy.cost(edge);
                if (cost <= 0) {
                    throw new IllegalArgumentException("Routing strategies must assign positive costs.");
                }
                long candidate = Math.addExact(visit.cost(), cost);
                Place next = edge.otherEnd(visit.place());
                if (candidate < costs.getOrDefault(next, Long.MAX_VALUE)) {
                    costs.put(next, candidate);
                    previous.put(next, edge);
                    pending.add(new Visit(next, candidate));
                }
            }
        }
        return Optional.empty();
    }

    private static Route reconstruct(Place start, Place end, Map<Place, Walkway> previous) {
        List<Walkway> legs = new ArrayList<>();
        for (Place place = end; place != start; ) {
            Walkway leg = previous.get(place);
            legs.add(leg);
            place = leg.otherEnd(place);
        }
        Collections.reverse(legs);
        return new Route(start, legs);
    }

    private record Visit(Place place, long cost) {}
}
