package edu.lsus.campusmap.ui;

import edu.lsus.campusmap.events.RouteChange;
import edu.lsus.campusmap.events.RouteObserver;
import edu.lsus.campusmap.model.CampusGraph;
import edu.lsus.campusmap.model.Place;
import edu.lsus.campusmap.model.Walkway;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

final class CampusMapPanel extends JPanel implements RouteObserver {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 490;
    private static final Color INK = new Color(35, 29, 51);
    private static final Color LAND = new Color(244, 242, 231);
    private static final Color GOLD = new Color(234, 174, 70);
    private static final Color LINE = new Color(183, 177, 171);
    private static final Color COVERED = new Color(91, 131, 120);
    private static final Color ROUTE = new Color(102, 54, 161);

    private final CampusGraph graph;
    private RouteChange selection;

    CampusMapPanel(CampusGraph graph, Consumer<Place> onSelection) {
        this.graph = graph;
        setBackground(LAND);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setToolTipText("Select buildings on the map or use the location menus.");
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                double scale = mapScale();
                for (Place place : Place.values()) {
                    double x = horizontalOffset(scale) + place.x() * scale;
                    double y = verticalOffset(scale) + place.y() * scale;
                    if (event.getPoint().distance(x, y) <= 16 * scale) {
                        onSelection.accept(place);
                        return;
                    }
                }
            }
        });
    }

    @Override
    public void onRouteChange(RouteChange change) {
        selection = change;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        double scale = mapScale();
        g.translate(horizontalOffset(scale), verticalOffset(scale));
        g.scale(scale, scale);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        drawHeading(g);
        for (Walkway edge : graph.walkways()) {
            g.setColor(edge.modeledCovered() ? COVERED : LINE);
            g.setStroke(edge.modeledCovered()
                    ? new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10, new float[]{6, 6}, 0)
                    : new BasicStroke(2));
            drawEdge(g, edge);
        }
        if (selection != null) {
            selection.route().ifPresent(route -> {
                g.setStroke(new BasicStroke(7, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.setColor(ROUTE);
                route.legs().forEach(edge -> drawEdge(g, edge));
            });
        }
        for (Place place : Place.values()) {
            drawPlace(g, place);
        }
        drawLegend(g);
        g.dispose();
    }

    private double mapScale() {
        return Math.min(getWidth() / (double) WIDTH, getHeight() / (double) HEIGHT);
    }

    private double horizontalOffset(double scale) { return (getWidth() - WIDTH * scale) / 2; }
    private double verticalOffset(double scale) { return (getHeight() - HEIGHT * scale) / 2; }

    private void drawHeading(Graphics2D g) {
        g.setColor(INK);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
        g.drawString("CENTRAL CAMPUS", 28, 34);
        g.drawString("N ↑", 742, 34);
    }

    private void drawEdge(Graphics2D g, Walkway edge) {
        g.drawLine(edge.first().x(), edge.first().y(), edge.second().x(), edge.second().y());
    }

    private void drawPlace(Graphics2D g, Place place) {
        int x = place.x();
        int y = place.y();
        boolean endpoint = selection != null && (place == selection.start() || place == selection.destination());
        g.setColor(INK);
        g.fillOval(x - 10, y - 10, 20, 20);
        g.setColor(endpoint ? GOLD : Color.WHITE);
        g.fillOval(x - 7, y - 7, 14, 14);

        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        int textX = x + 15;
        int textY = y + 5;
        if (place == Place.LIBRARY) {
            textX = x - 83;
            textY = y + 30;
        } else if (place == Place.BRONSON) {
            textX = x - 50;
            textY = y - 16;
        } else if (place == Place.BUSINESS) {
            textX = x - 77;
            textY = y - 16;
        } else if (place == Place.UNIVERSITY_CENTER) {
            textX = x - 52;
            textY = y - 16;
        } else if (place == Place.CIRCLE) {
            textX = x - 96;
            textY = y + 28;
        }
        g.setColor(LAND);
        int textWidth = g.getFontMetrics().stringWidth(place.mapLabel());
        g.fillRoundRect(textX - 4, textY - 15, textWidth + 8, 20, 8, 8);
        g.setColor(INK);
        g.drawString(place.mapLabel(), textX, textY);
    }

    private void drawLegend(Graphics2D g) {
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        g.setColor(ROUTE);
        g.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(30, 460, 55, 460);
        g.setColor(INK);
        g.drawString("Selected route", 64, 465);
        g.setColor(COVERED);
        g.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10, new float[]{5, 5}, 0));
        g.drawLine(195, 460, 220, 460);
        g.setColor(INK);
        g.drawString("Modeled covered link", 228, 465);
        g.drawString("Schematic • not to scale", 595, 465);
    }
}
