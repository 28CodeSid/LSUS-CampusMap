package edu.lsus.campusmap.ui;

import edu.lsus.campusmap.events.RouteController;
import edu.lsus.campusmap.model.CampusGraph;
import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.routing.ConfigurableCoverage;
import edu.lsus.campusmap.routing.RouteFinder;
import edu.lsus.campusmap.routing.RouteStrategy;
import edu.lsus.campusmap.routing.ShortestWalking;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

public final class CampusMapView extends JPanel {
    private static final Color PURPLE = new Color(45, 28, 65);
    private static final Color CREAM = new Color(250, 247, 240);
    private final JComboBox<Place> start = new JComboBox<>(Place.values());
    private final JComboBox<Place> end = new JComboBox<>(Place.values());
    private final JComboBox<RoutingOption> policy = new JComboBox<>(new RoutingOption[]{
            new RoutingOption("Shortest walking", new ShortestWalking()),
            new RoutingOption("Prefer covered paths", new ConfigurableCoverage(3))
    });
    private final RouteController controller;
    private boolean suppressChanges;
    private boolean selectStart = true;

    public CampusMapView(CampusGraph graph) {
        super(new BorderLayout());
        controller = new RouteController(new RouteFinder(graph));
        CampusMapPanel map = new CampusMapPanel(graph, this::chooseOnMap);
        DirectionsPanel directions = new DirectionsPanel();
        RouteSummaryPanel summary = new RouteSummaryPanel();
        controller.subscribe(map);
        controller.subscribe(directions);
        start.setSelectedItem(Place.LIBRARY);
        end.setSelectedItem(Place.UNIVERSITY_CENTER);
        start.addActionListener(event -> refreshRoute());
        end.addActionListener(event -> refreshRoute());
        policy.addActionListener(event -> refreshRoute());

        add(buildHeader(), BorderLayout.NORTH);
        JPanel middle = new JPanel(new BorderLayout(1, 0));
        middle.setBackground(new Color(222, 217, 208));
        middle.add(map, BorderLayout.CENTER);
        JPanel routeDetails = new JPanel(new BorderLayout());
        routeDetails.add(directions, BorderLayout.CENTER);
        routeDetails.add(summary, BorderLayout.SOUTH);
        middle.add(routeDetails, BorderLayout.EAST);
        add(middle, BorderLayout.CENTER);

        JLabel footer = new JLabel("  Class project • Distances and walkway coverage are modeled examples.");
        footer.setOpaque(true);
        footer.setBackground(CREAM);
        footer.setBorder(BorderFactory.createEmptyBorder(9, 12, 9, 12));
        add(footer, BorderLayout.SOUTH);
        refreshRoute();
        controller.subscribe(summary);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(PURPLE);
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 14, 20));
        JLabel title = new JLabel("LSUS Campus Map");
        title.setForeground(Color.WHITE);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 30f));
        title.setAlignmentX(LEFT_ALIGNMENT);
        header.add(title);
        JLabel subtitle = new JLabel("Choose buildings from the menus or click the start and destination on the map.");
        subtitle.setForeground(new Color(232, 220, 242));
        subtitle.setAlignmentX(LEFT_ALIGNMENT);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);
        header.add(Box.createVerticalStrut(9));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controls.setOpaque(false);
        controls.setAlignmentX(LEFT_ALIGNMENT);
        addControl(controls, "From", start);
        addControl(controls, "To", end);
        addControl(controls, "Route", policy);
        JButton swap = new JButton("Swap");
        swap.addActionListener(event -> swapEndpoints());
        controls.add(swap);
        header.add(controls);
        return header;
    }

    private static void addControl(JPanel parent, String label, JComboBox<?> input) {
        JLabel title = new JLabel(label);
        title.setLabelFor(input);
        title.setForeground(Color.WHITE);
        parent.add(title);
        parent.add(input);
    }

    private void chooseOnMap(Place place) {
        if (selectStart) {
            start.setSelectedItem(place);
        } else {
            end.setSelectedItem(place);
        }
        selectStart = !selectStart;
    }

    private void swapEndpoints() {
        Place previousStart = (Place) start.getSelectedItem();
        suppressChanges = true;
        start.setSelectedItem(end.getSelectedItem());
        end.setSelectedItem(previousStart);
        suppressChanges = false;
        refreshRoute();
    }

    private void refreshRoute() {
        if (!suppressChanges) {
            RoutingOption option = (RoutingOption) policy.getSelectedItem();
            controller.plan((Place) start.getSelectedItem(), (Place) end.getSelectedItem(),
                    option.label(), option.strategy());
        }
    }

    private record RoutingOption(String label, RouteStrategy strategy) {
        @Override
        public String toString() { return label; }
    }
}
