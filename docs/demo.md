# In-class demonstration

1. Open the app on the default route from **Noel Memorial Library** to **University Center**. Show the highlighted path through **Bronson Hall** and the **155 m** modeled distance.
2. Choose **Prefer covered paths**. Point out that the path moves to **Business & Education Building** and shows **215 m**. The route and directions change together.
3. Open the Strategy UML. Explain that both policies implement `RouteStrategy`, and that `RouteFinder` uses the selected implementation when it compares links.
4. Open the Observer UML. Explain how `RouteController` sends one `RouteChange` event to both the map and directions panel. Show the registration lines in `CampusMapView`.
5. Show the actual pull requests. Each presenter explains their own pattern, the extension they contributed to the other pattern, and which interface made the extension possible.

Backup: run `bash scripts/run.sh demo` to print both comparisons, and `bash scripts/run.sh test` to verify them. Keep the example data label visible during the demo.
