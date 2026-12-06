# LSUS Campus Map

Students who are unfamiliar with LSUS can use this Java Swing project to see how modeled routes connect campus buildings. Choose two landmarks and compare a short walk with a route that favors covered walkways. The map highlights the selected route and updates the directions and route summary together.

![App showing the shortest modeled path to University Center](docs/map-preview.png)

The eight locations and their approximate relative positions come from the [official LSU Shreveport campus map](https://www.lsus.edu/why-lsus/campus-map). This project draws an original schematic. Walkway connections, lengths, and coverage are illustrative data for the assignment. Use the official campus map for real-world wayfinding.

## Run with IntelliJ

1. Open this folder as a project and select **JDK 17** or later as the project SDK.
2. Mark `src/main/java` as **Sources Root** and `src/test/java` as **Test Sources Root** if IntelliJ has not already recognized them.
3. Open `CampusMapApp.java` and run `main()`. To run the checks, use `CampusMapTests.main()`.

From a terminal with Bash and a JDK:

```bash
bash scripts/run.sh        # interactive desktop map
bash scripts/run.sh demo   # terminal comparison of both routes
bash scripts/run.sh test   # routing, Observer and UI interaction checks
```

## Design

- **Strategy.** `RouteFinder` receives a `RouteStrategy`. `ShortestWalking` uses distance as cost. The app's covered-path option uses `ConfigurableCoverage(3)` to triple the cost of uncovered links. Equal-cost routes favor the shorter walking distance.
- **Observer.** `RouteController` publishes a `RouteChange` after each request and sends the latest result to newly registered observers. `CampusMapPanel`, `DirectionsPanel`, and `RouteSummaryPanel` subscribe independently through `RouteObserver`.
- **Integration.** `CampusMapView` supplies the selected strategy and registers the observers. Switching a strategy reruns the search and sends the result to all three views.

[Strategy UML](docs/uml/strategy.svg) · [Observer UML](docs/uml/observer.svg) · [Overall UML](docs/uml/overall.svg) · [Team roles and extensions](docs/contributions.md) · [In-class demo](docs/demo.md) · [GitHub setup](docs/github.md)
