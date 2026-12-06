package edu.lsus.campusmap;
import edu.lsus.campusmap.model.Walkway;
import edu.lsus.campusmap.events.RouteChange;
import edu.lsus.campusmap.events.RouteController;
import edu.lsus.campusmap.events.RouteObserver;
import edu.lsus.campusmap.model.CampusGraph;
import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.model.Route;
import edu.lsus.campusmap.routing.PreferCovered;
import edu.lsus.campusmap.routing.ConfigurableCoverage;
import edu.lsus.campusmap.routing.RouteFinder;
import edu.lsus.campusmap.routing.ShortestWalking;
import edu.lsus.campusmap.ui.CampusMapView;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Container;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public final class CampusMapTests {
    public static void main(String[] args) throws Exception {
        checkRouting();
        checkObservers();
        SwingUtilities.invokeAndWait(CampusMapTests::checkView);
        System.out.println("All campus map checks passed.");
    }

    private static void checkRouting() {
        RouteFinder finder = new RouteFinder(CampusGraph.lsusDemo());
        Route shortest = finder.find(Place.LIBRARY, Place.UNIVERSITY_CENTER, new ShortestWalking()).orElseThrow();
        equal(List.of(Place.LIBRARY, Place.BRONSON, Place.UNIVERSITY_CENTER), shortest.stops());
        equal(155L, shortest.totalMeters());
        Route covered = finder.find(Place.LIBRARY, Place.UNIVERSITY_CENTER, new PreferCovered()).orElseThrow();
        equal(List.of(Place.LIBRARY, Place.BUSINESS, Place.UNIVERSITY_CENTER), covered.stops());
        equal(215L, covered.totalMeters());
        equal(215L, covered.coveredMeters());
        equal(155L, finder.find(Place.LIBRARY,Place.UNIVERSITY_CENTER,
                new ConfigurableCoverage(1)).orElseThrow().totalMeters());
        equal(215L, finder.find(Place.LIBRARY, Place.UNIVERSITY_CENTER,
                new ConfigurableCoverage(3)).orElseThrow().totalMeters());
        equal(List.of(Place.LIBRARY), finder.find(Place.LIBRARY, Place.LIBRARY, new ShortestWalking())
                .orElseThrow().stops());
        equal(true, new RouteFinder(new CampusGraph(List.of()))
                .find(Place.LIBRARY, Place.UNIVERSITY_CENTER, new ShortestWalking()).isEmpty());
RouteFinder tieFinder = new RouteFinder(new CampusGraph(List.of(
        new Walkway(Place.LIBRARY, Place.BRONSON, 30, false),
        new Walkway(Place.BRONSON, Place.UNIVERSITY_CENTER, 10, true),
        new Walkway(Place.LIBRARY, Place.BUSINESS, 50, true),
        new Walkway(Place.BUSINESS, Place.UNIVERSITY_CENTER, 50, true)
)));
Route tieWinner = tieFinder.find(Place.LIBRARY, Place.UNIVERSITY_CENTER,
        new ConfigurableCoverage(3)).orElseThrow();
equal(40L, tieWinner.totalMeters());
    }

    private static void checkObservers() {
        RouteController controller = new RouteController(new RouteFinder(CampusGraph.lsusDemo()));
        List<RouteChange> first = new ArrayList<>();
        List<RouteChange> second = new ArrayList<>();
        RouteObserver observer = first::add;
        controller.subscribe(observer);
        controller.subscribe(observer);
        controller.subscribe(second::add);
        RouteChange change = controller.plan(Place.LIBRARY, Place.UNIVERSITY_CENTER, "shortest", new ShortestWalking());
        equal(List.of(change), first);
        equal(List.of(change), second);
        controller.unsubscribe(observer);
        controller.plan(Place.LIBRARY, Place.UNIVERSITY_CENTER, "covered", new PreferCovered());
        equal(1, first.size());
        equal(2, second.size());
        List<RouteChange> lateUpdates = new ArrayList<>();
        RouteObserver lateObserver = lateUpdates::add;
        controller.subscribe (lateObserver);
        equal(List.of(second.get(1)),lateUpdates);
        controller.subscribe (lateObserver);
        equal(1, lateUpdates.size());
    }

    private static void checkView() {
        CampusMapView view = new CampusMapView(CampusGraph.lsusDemo());
        view.setSize(view.getPreferredSize());
        layout(view);

        JTextArea directions = (JTextArea) find(view, component -> component instanceof JTextArea);
        equal(true, directions.getText().contains("155 m"));
        JLabel summary = (JLabel) find(view, component -> component instanceof JLabel label
                && "Route summary".equals(label.getAccessibleContext().getAccessibleName()));
        equal("2 stops · 155 m modeled uncovered", summary.getText());
        JComboBox<?> policy = (JComboBox<?>) find(view, component -> component instanceof JComboBox<?> combo
                && combo.getItemCount() == 2);
        policy.setSelectedIndex(1);
        equal(true, directions.getText().contains("215 m"));
        equal("2 stops · 0 m modeled uncovered", summary.getText());
        ((JButton) find(view, component -> component instanceof JButton button && button.getText().equals("Swap")))
                .doClick(0);
        equal(true, directions.getText().contains("Start at University Center."));

        Component map = find(view, component -> component.getClass().getSimpleName().equals("CampusMapPanel"));
        map.setSize(800, 490);
        map.dispatchEvent(new MouseEvent(map, MouseEvent.MOUSE_CLICKED, 0, 0, 358, 181, 1, false, MouseEvent.BUTTON1));
        map.dispatchEvent(new MouseEvent(map, MouseEvent.MOUSE_CLICKED, 0, 0, 647, 130, 1, false, MouseEvent.BUTTON1));
        equal(true, directions.getText().contains("Start at Bronson Hall."));
        var image = new BufferedImage(800, 490, BufferedImage.TYPE_INT_RGB);
        var graphics = image.createGraphics();
        map.paint(graphics);
        graphics.dispose();
    }

    private static void layout(Container container) {
        container.doLayout();
        for (Component child : container.getComponents()) {
            if (child instanceof Container nested) {
                layout(nested);
            }
        }
    }

    private static Component find(Container container, Predicate<Component> matches) {
        for (Component component : container.getComponents()) {
            if (matches.test(component)) {
                return component;
            }
            if (component instanceof Container child) {
                Component result = find(child, matches);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }

    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
