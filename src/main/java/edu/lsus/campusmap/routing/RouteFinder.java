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
        Comparator<Visit> order = Comparator.comparingLong(Visit::cost)
                .thenComparingLong(Visit::meters)
                .thenComparing(Visit::place);
        Map<Place, Visit> bestVisits = new EnumMap<>(Place.class);
        Map<Place, Walkway> previous = new EnumMap<>(Place.class);
        PriorityQueue<Visit> pending = new PriorityQueue<>(order);
        Visit initial = new Visit(start, 0, 0);
        bestVisits.put(start, initial);
        pending.add(initial);

        while (!pending.isEmpty()) {
            Visit visit = pending.remove();
            if (!visit.equals(bestVisits.get(visit.place()))) {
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
                Place next = edge.otherEnd(visit.place());
                Visit candidate = new Visit(next, Math.addExact(visit.cost(), cost), visit.meters() + edge.meters());
                Visit best = bestVisits.get(next);
                if (best == null || order.compare(candidate, best) < 0) {
                    bestVisits.put(next, candidate);
                    previous.put(next, edge);
                    pending.add(candidate);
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

    private record Visit(Place place, long cost, long meters) {}
}
