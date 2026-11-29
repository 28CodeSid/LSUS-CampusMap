package edu.lsus.campusmap.events;

import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.model.Route;

import java.util.Optional;

public record RouteChange(Place start, Place destination, String strategyName, Optional<Route> route) {}
