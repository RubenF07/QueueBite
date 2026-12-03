# Individual writeup: Krishanth

## What changed from the spec, and why?

Our spec described two designs at once: an `OrderManager` that notifies the view
through an observer, and an `OrderModel` whose results the controller passes to
the view. We built the first, because the system diagram and test plan used it.
Smaller changes followed. `toList()` replaced `toArray()`, because Java can't
easily create a generic array. An item name now needs at least one letter,
because the spec gave two different rules. The menu gained an exit option, which
half of the spec had left out.

## What does "separation of concerns" mean to me now, versus Week 10?

During Deliverable 3 I asked whether running the app counted as using a view,
when the model was supposed to stand alone. The answer is that a view can exist
as long as the model doesn't need it. The dependency goes one way: the view
reads `Order` objects, and the model imports nothing from the view.

## Where did keeping the model and view apart pay off?

It paid off in testing and in the rush lane. All 61 tests run without a view or
a `Scanner`. The "rush first" rule lives only in `OrderManager`, so the view's
position numbers stayed correct without any change to how they are computed.

## What did the D4 feature reveal, and what would I draw differently?

The rush lane touched the four classes we predicted, and the second lane was
just another instance of the same queue. It also led me to ask where our generic
`QueueInterface<T>` was used. Nothing used it. It became a real interface that
`LinkedQueue` implements and `OrderManager` depends on. If I started over, I
would draw that interface between `OrderManager` and `LinkedQueue`, and settle on
one design before writing method signatures.

## Where did MVC feel like overhead, and how did we handle it?

One yes/no question about rush orders meant changes to the view, the controller,
`OrderManager`, and `Order`. We kept each change small: the view reads the
answer, the controller passes it on, and the model decides what it means.


## How did my use of GenAI shift across all three projects?

In Project 3 I used AI to draft the class design, system diagram, and model/view
section of the spec. For the prototypes and final build, Claude Code wrote most
of the code, tests, and README from my prompts, including the view and controller
assigned to me.
