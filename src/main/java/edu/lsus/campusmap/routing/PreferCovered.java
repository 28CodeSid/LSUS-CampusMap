package edu.lsus.campusmap.routing;

import edu.lsus.campusmap.model.Walkway;

public final class PreferCovered implements RouteStrategy {
    @Override
    public long cost(Walkway walkway) {
        return walkway.modeledCovered() ? walkway.meters() : walkway.meters() * 3L;
    }
}
