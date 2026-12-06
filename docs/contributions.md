# Design patterns and contributions

| Student | Pattern responsibility | Extension |
| --- | --- | --- |
| Siddhant Upadhayay (`28CodeSid`) | Strategy. Worked through the equal-cost routing test and reproduced the failure in his local copy. | A standalone route summary is the proposed Observer extension for Sid's side of the project. Codex prepared the review implementation. |
| Prashant Baniya (`prashantbaniya2`) | Observer. Updated `RouteController` so late subscribers receive the latest route, checked duplicate subscriptions, and updated the UML. | Added and tested `ConfigurableCoverage` through the existing `RouteStrategy` interface. [Merged pull request #1](https://github.com/28CodeSid/LSUS-CampusMap/pull/1) |

The starter and final review changes were prepared with Codex. The Git history records Prashant's changes in PR #1. Add the link and a description of any further code Sid reviews, changes, and commits before submitting.

## Extension points

**Strategy.** The UI passes `ConfigurableCoverage` into the existing `RouteFinder.find(..., RouteStrategy)` call. The coverage extension uses the same cost contract as the existing policies. It plugs into the UI without editing those policies or the search implementation. The separate tie-breaking change orders paths first by total cost and then by total distance.

**Observer.** `RouteSummaryPanel` implements `RouteObserver` and subscribes through `RouteController.subscribe()`. It reads the event's route to show stops and uncovered distance. Stops include the destination and exclude the starting landmark. Only the UI wiring registers and places the new panel. The controller and original observers need no changes to accommodate it.

[Strategy UML](uml/strategy.svg) · [Observer UML](uml/observer.svg) · [Overall UML](uml/overall.svg)
