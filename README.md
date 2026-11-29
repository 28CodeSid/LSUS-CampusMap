# LSUS Campus Map

CSC 285 final group project. An interactive Java Swing map for choosing two LSUS landmarks and comparing sample walking routes. Select buildings from the menus or click two map pins in order. The app updates the route highlight and step-by-step directions together.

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

- **Strategy.** `RouteFinder` receives a `RouteStrategy`. `ShortestWalking` uses distance as cost. `PreferCovered` applies triple cost to an uncovered link, so a longer route can win if the modeled route has more coverage.
- **Observer.** `RouteController` publishes a `RouteChange` after each request. `CampusMapPanel` redraws the map. `DirectionsPanel` updates the text. Both implement `RouteObserver` and subscribe independently.
- **Integration.** `CampusMapView` wires the app together. Switching the route strategy reruns the same search and broadcasts one result to both views.

[Strategy UML](docs/uml/strategy.svg) · [Observer UML](docs/uml/observer.svg) · [Overall UML](docs/uml/overall.svg) · [Team roles and extensions](docs/contributions.md) · [In-class demo](docs/demo.md) · [GitHub setup](docs/github.md)
