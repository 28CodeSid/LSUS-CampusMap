package edu.lsus.campusmap.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class CampusGraph {
    private final List<Walkway> walkways;
    private final Map<Place, List<Walkway>> adjacency = new EnumMap<>(Place.class);

    public CampusGraph(List<Walkway> walkways) {
        this.walkways = List.copyOf(walkways);
        for (Place place : Place.values()) {
            adjacency.put(place, this.walkways.stream()
                    .filter(edge -> edge.first() == place || edge.second() == place)
                    .toList());
        }
    }

    public List<Walkway> walkways() { return walkways; }
    public List<Walkway> neighbors(Place place) { return adjacency.get(place); }

    public static CampusGraph lsusDemo() {
        return new CampusGraph(List.of(
                new Walkway(Place.LIBRARY, Place.BRONSON, 75, false),
                new Walkway(Place.BRONSON, Place.UNIVERSITY_CENTER, 80, false),
                new Walkway(Place.LIBRARY, Place.BUSINESS, 120, true),
                new Walkway(Place.BUSINESS, Place.UNIVERSITY_CENTER, 95, true),
                new Walkway(Place.BUSINESS, Place.BRONSON, 55, false),
                new Walkway(Place.LIBRARY, Place.CIRCLE, 60, false),
                new Walkway(Place.CIRCLE, Place.ADMINISTRATION, 50, true),
                new Walkway(Place.CIRCLE, Place.BRONSON, 80, false),
                new Walkway(Place.ADMINISTRATION, Place.SCIENCE, 90, false),
                new Walkway(Place.BRONSON, Place.SCIENCE, 50, false),
                new Walkway(Place.SCIENCE, Place.TECHNOLOGY, 55, true),
                new Walkway(Place.TECHNOLOGY, Place.UNIVERSITY_CENTER, 65, false)));
    }
}
