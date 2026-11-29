# Team roles and extension points

These are proposed roles for the group. The starter commits are AI-assisted and use assistant authorship. Review the starter together and make actual code contributions from your own GitHub accounts. Follow your course policy on AI-assisted work.

| Person | Pattern to own | Extension in their teammate’s pattern |
| --- | --- | --- |
| Siddhant / @28CodeSid | Strategy. Define and maintain the `RouteStrategy` cost contract, baseline distance strategy, and Strategy UML. | Observer. Design and implement improvements to `DirectionsPanel` using `RouteObserver`. |
| @prashantbaniya2 | Observer. Define and maintain `RouteObserver`, the publisher, its baseline map subscriber, and Observer UML. | Strategy. Design and implement improvements to `PreferCovered` using `RouteStrategy`. |

The reference app includes both extensions. For an independent contribution, Sid could design tie handling for the baseline route search and add an alternate directions view by implementing `RouteObserver`. The teammate could design an additional observer event or notification behavior in the owned pattern and add a separately configurable policy that implements `RouteStrategy`. Agree on interface changes on the owner’s branch before building an extension. Register new implementations in `CampusMapView`.

An Observer extension can subscribe through `RouteController.subscribe()` and consume `RouteChange`. A Strategy extension supplies a positive per-walkway cost through `RouteStrategy.cost()`, which the view passes to the existing route finder. The extension classes can use these contracts directly.

| Student | Pattern work and PR link | Extension work and PR link |
| --- | --- | --- |
| Siddhant | Fill in when contributed | Fill in when contributed |
| @prashantbaniya2 | Fill in when contributed | Fill in when contributed |
