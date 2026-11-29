package edu.lsus.campusmap.events;

@FunctionalInterface
public interface RouteObserver {
    void onRouteChange(RouteChange change);
}
