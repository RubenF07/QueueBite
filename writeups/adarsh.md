# Individual writeup: Adarsh

## My part

The spec assigned me `OrderItem`, `Order`, `OrderQueueListener`, and their tests. In the spec document, I worked on where validation lives and the
test plan.

## What changed from the spec, and why?

Our spec described two designs at once: an `OrderManager` with an observer, and
an `OrderModel` whose results the controller passes to the view. The first was
built, because the system diagram and test plan used it. For item names,
the spec gave two rules: not only digits, or at least one letter. The final
version requires a letter, so `!!!` is rejected and `7Up` is allowed. Names are
now checked before the quantity is asked for.


## Where did keeping the model and view apart pay off?

All 61 tests run without a view or a `Scanner`. The validation rules live
in `OrderItem` and `Order`, so they would still hold if a GUI replaced the
console.

## What did the D4 feature reveal, and what would I draw differently?

The rush lane touched the four classes predicted in Deliverable 3: `Order`,
`OrderManager`, the controller, and the view. `Order` only needed a
`rush` field, a getter, and a second constructor. It stayed immutable, and
`OrderItem` and `OrderQueueListener` did not change for the feature.

## Where did MVC feel like overhead, and how did we handle it?

One yes/no question about rush orders meant changes in four classes. Each change
was small: the view reads the answer, the controller passes it on, and the model
decides what it means.


## How did my use of GenAI shift across all three projects?

In Project 3, our spec says I used GenAI to map bad-input cases to classes, to
write test cases for the test plan, and for ideas about common problems. The
code and tests for the classes assigned to me were written by Claude Code.
