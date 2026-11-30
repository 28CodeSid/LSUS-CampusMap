package edu.lsus.campusmap.routing;

import edu.lsus.campusmap.model.Walkway;

public final class ConfigurableCoverage implements RouteStrategy {
    private final int uncoveredMultiplier;

    public ConfigurableCoverage(int uncoveredMultiplier) {
        if (uncoveredMultiplier < 1) {
            throw new IllegalArgumentException("Multiplier must be at least 1.");
        }
        this.uncoveredMultiplier = uncoveredMultiplier;
    }

    @Override
    public long cost(Walkway walkway) {
        if (walkway.modeledCovered()) {
            return walkway.meters();
        }
        return (long) walkway.meters() * uncoveredMultiplier;
    }
}
