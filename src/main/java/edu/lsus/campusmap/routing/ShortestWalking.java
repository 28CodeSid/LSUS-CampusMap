package edu.lsus.campusmap.routing;

import edu.lsus.campusmap.model.Walkway;

public final class ShortestWalking implements RouteStrategy {
    @Override
    public long cost(Walkway walkway) {
        return walkway.meters();
    }
}
