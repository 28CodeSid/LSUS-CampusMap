package edu.lsus.campusmap.ui;

import edu.lsus.campusmap.events.RouteChange;
import edu.lsus.campusmap.events.RouteObserver;
import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.model.Route;
import edu.lsus.campusmap.model.Walkway;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

final class DirectionsPanel extends JPanel implements RouteObserver {
    private final JTextArea detail = new JTextArea();

    DirectionsPanel() {
        super(new BorderLayout(0, 12));
        setPreferredSize(new Dimension(280, 420));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 16, 20));
        JLabel title = new JLabel("Route directions");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        add(title, BorderLayout.NORTH);

        detail.setEditable(false);
        detail.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        detail.setLineWrap(true);
        detail.setWrapStyleWord(true);
        detail.getAccessibleContext().setAccessibleName("Current route directions");
        JScrollPane scroll = new JScrollPane(detail);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        add(scroll, BorderLayout.CENTER);
    }

    @Override
    public void onRouteChange(RouteChange change) {
        detail.setText(change.route().map(route -> describe(change.strategyName(), route))
                .orElse("No modeled route connects these buildings."));
        detail.setCaretPosition(0);
    }

    private static String describe(String policy, Route route) {
        StringBuilder result = new StringBuilder(policy)
                .append("\n").append(route.totalMeters()).append(" m modeled distance")
                .append("\n").append(route.coveredMeters()).append(" m modeled as covered")
                .append("\n\n");
        if (route.legs().isEmpty()) {
            return result.append("You selected the same building for both ends.").toString();
        }

        List<Place> stops = route.stops();
        result.append("Start at ").append(stops.get(0)).append(".\n\n");
        for (int index = 0; index < route.legs().size(); index++) {
            Walkway leg = route.legs().get(index);
            result.append(index + 1).append(". Continue to ").append(stops.get(index + 1)).append(".\n")
                    .append(leg.meters()).append(" m");
            if (leg.modeledCovered()) {
                result.append(" · modeled covered");
            }
            result.append("\n\n");
        }
        return result.toString();
    }
}
