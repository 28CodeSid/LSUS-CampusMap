# In-class demonstration

1. **Sid:** Start at **Noel Memorial Library** and select **University Center**. The shortest route goes through **Bronson Hall**. The summary below the directions shows **2 stops · 155 m modeled uncovered**.
2. **Sid:** Show the [Strategy UML](uml/strategy.svg). Explain that `RouteFinder` scores walkway segments through `RouteStrategy`. In the tie test, both sample routes cost 100. The search favors the 40 m route.
3. **Prashant:** Choose **Prefer covered paths**. The route now passes through **Business & Education Building**, and the modeled distance is **215 m**. The summary reads **2 stops · 0 m modeled uncovered**. Explain how the multiplier of three changes the cost of uncovered links.
4. **Prashant:** Show the [Observer UML](uml/observer.svg). `RouteController` sends one `RouteChange` to the map, directions, and summary. The summary subscribes after the initial calculation and receives the current route immediately.
5. **Both:** Show the [overall diagram](uml/overall.svg) and [contribution record](contributions.md). Point to the relevant commits and describe who worked on each change.

If the app window is unavailable, run `bash scripts/run.sh demo` to print both routes. Run `bash scripts/run.sh test` to show the checks, including the routing tie and the summary update.
