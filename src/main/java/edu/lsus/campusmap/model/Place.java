package edu.lsus.campusmap.model;

public enum Place {
    ADMINISTRATION("Administration Building", "Administration", 268, 412),
    BRONSON("Bronson Hall", "Bronson Hall", 358, 181),
    BUSINESS("Business & Education Building", "Business & Education", 481, 83),
    CIRCLE("Circle of Excellence", "Circle of Excellence", 163, 357),
    LIBRARY("Noel Memorial Library", "Noel Library", 126, 214),
    SCIENCE("Science Building", "Science Building", 439, 281),
    TECHNOLOGY("Technology Center", "Technology Center", 596, 263),
    UNIVERSITY_CENTER("University Center", "University Center", 647, 130);

    private final String label;
    private final String mapLabel;
    private final int x;
    private final int y;

    Place(String label, String mapLabel, int x, int y) {
        this.label = label;
        this.mapLabel = mapLabel;
        this.x = x;
        this.y = y;
    }

    public String mapLabel() { return mapLabel; }
    public int x() { return x; }
    public int y() { return y; }

    @Override
    public String toString() { return label; }
}
