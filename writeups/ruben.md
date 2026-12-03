# Individual writeup: Ruben

## My part

The spec assigned me `QueueInterface`, `LinkedQueue`, `EmptyQueueException`, and the queue tests. In the spec document, I worked on the division of work and the
revised scope. I wrote the first versions of `LinkedQueue` and `QueueInterface`,
and most of `LinkedQueueTest`.

## What changed from the spec, and why?

Our spec described two designs at once: an `OrderManager` with an observer, and
an `OrderModel` whose results the controller passes to the view. The first was
built, because the system diagram and test plan used it. In the queue,
`toList()` replaced `toArray()`, because Java can't easily create a generic
array. The first `LinkedQueue` was doubly linked and accepted `null`. It is now
singly linked and rejects `null`, as the spec says.

## Where did keeping the model and view apart pay off?

All 61 tests run without a view or a `Scanner`. The queue knows nothing
about orders or the console, so `LinkedQueueTest` can test it with plain strings.

## What did the D4 feature reveal, and what would I draw differently?

The rush lane touched the four classes predicted in Deliverable 3: `Order`,
`OrderManager`, the controller, and the view. The second lane is
just another instance of the same queue. `QueueInterface<T>` was first a class
that nothing used. It is now an interface that `OrderManager` depends on.


## Where did MVC feel like overhead, and how did we handle it?

One yes/no question about rush orders meant changes in four classes. Each change
was small: the view reads the answer, the controller passes it on, and the model
decides what it means.


## How did my use of GenAI shift across all three projects?

In Project 3, our spec says I used GenAI to process and consolidate our planning
documents. Claude Code later turned `QueueInterface` into an interface, cleaned
up `LinkedQueue`, and fixed and extended `LinkedQueueTest`.

