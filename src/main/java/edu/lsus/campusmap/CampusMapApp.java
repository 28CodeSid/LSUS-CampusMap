package edu.lsus.campusmap;

import edu.lsus.campusmap.events.RouteController;
import edu.lsus.campusmap.model.CampusGraph;
import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.routing.PreferCovered;
import edu.lsus.campusmap.routing.RouteFinder;
import edu.lsus.campusmap.routing.ShortestWalking;
import edu.lsus.campusmap.ui.CampusMapView;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.util.stream.Collectors;

public final class CampusMapApp {
    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("demo")) {
            runDemo();
        } else if (args.length == 0) {
            SwingUtilities.invokeLater(CampusMapApp::showMap);
        } else {
            System.err.println("Usage: CampusMapApp [demo]");
            System.exit(2);
        }
    }

    private static void showMap() {
        JFrame frame = new JFrame("LSUS Campus Map");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new CampusMapView(CampusGraph.lsusDemo()));
        frame.setMinimumSize(new Dimension(1030, 620));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void runDemo() {
        RouteController controller = new RouteController(new RouteFinder(CampusGraph.lsusDemo()));
        controller.subscribe(change -> change.route().ifPresent(route ->
                System.out.printf("%s: %s (%d m)%n", change.strategyName(),
                        route.stops().stream().map(Place::toString).collect(Collectors.joining(" → ")),
                        route.totalMeters())));
        controller.plan(Place.LIBRARY, Place.UNIVERSITY_CENTER, "Shortest walking", new ShortestWalking());
        controller.plan(Place.LIBRARY, Place.UNIVERSITY_CENTER, "Prefer covered paths", new PreferCovered());
    }
}
