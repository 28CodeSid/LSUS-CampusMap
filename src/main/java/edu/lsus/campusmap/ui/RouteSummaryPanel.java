package edu.lsus.campusmap.ui;

import edu.lsus.campusmap.events.RouteChange;
import edu.lsus.campusmap.events.RouteObserver;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;

final class RouteSummaryPanel extends JPanel implements RouteObserver {
    private final JLabel summary = new JLabel("No route available");

    RouteSummaryPanel() {
        super(new BorderLayout());
        setBackground(new Color(244, 238, 250));
        setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        summary.getAccessibleContext().setAccessibleName("Route summary");
        add(summary, BorderLayout.CENTER);
    }

    @Override
    public void onRouteChange(RouteChange change) {
        summary.setText(change.route().map(route -> {
            if (route.legs().isEmpty()) {
                return "You are already at your destination.";
            }
            int stops = route.legs().size();
            long uncoveredMeters = route.totalMeters() - route.coveredMeters();
            return stops + (stops == 1 ? " stop" : " stops") + " · " + uncoveredMeters + " m modeled uncovered";
        }).orElse("No route available"));
    }
}
