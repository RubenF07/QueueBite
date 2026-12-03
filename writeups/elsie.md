# Individual writeup: Elsie


## My part

The spec assigned me `OrderManager`, `QueueBiteApp`, `RecordingListener`, and the
`OrderManager` tests. In the spec document, I was the main writer of the data & state and
method signatures sections.


## What changed from the spec, and why?

Our spec described two designs at once: an `OrderManager` with an observer, and
an `OrderModel` whose results the controller passes to the view. The first was
built, because the system diagram and test plan used it. That meant the
`OrderModel` and `ConsoleView` names in the method signatures were not used. The
rule that `placeOrder` throws `IllegalStateException` when IDs run out was kept,
and was added in the final build.


## Where did keeping the model and view apart pay off?

All 61 tests run without a view or a `Scanner`. `RecordingListener` stands
in for the view, so the tests can check that `OrderManager` notifies listeners
without printing anything.


## What did the D4 feature reveal, and what would I draw differently?

The rush lane touched the four classes predicted in Deliverable 3: `Order`,
`OrderManager`, the controller, and the view. The serving rule lives
only in `OrderManager`, which now holds two queues. Its snapshot lists rush
orders first, so the view's position numbers stayed correct.


## Where did MVC feel like overhead, and how did we handle it?

One yes/no question about rush orders meant changes in four classes. Each change
was small: the view reads the answer, the controller passes it on, and the model
decides what it means.


## How did my use of GenAI shift across all three projects?

In Project 3, I used GenAI to make my writing more concise. The
code and tests for the classes assigned to me were written by Claude Code.

