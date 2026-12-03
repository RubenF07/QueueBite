# QueueBite

A command-line restaurant order queue built with MVC. Orders are placed at the
back of a custom linked queue and completed from the front (FIFO). **Rush**
orders go in their own lane and are always served before regular orders. The
model pushes a snapshot of the queue to the view through an observer
(`OrderQueueListener`) every time the queue changes.

## Compile and run the program

You need a JDK, version 8 or later. Run these from the project folder:

```
javac -d bin src/model/*.java src/view/*.java src/controller/*.java
java -cp bin controller.QueueBiteApp
```

In Eclipse: right-click `QueueBiteApp` and choose *Run As > Java Application*.

| Menu option | What it does |
|-------------|--------------|
| `1` View queue | Shows every pending order and its position in line. Rush orders are listed first and tagged `[RUSH]`. |
| `2` Add order | Enter an item name, then a quantity. Repeat for more items, then type `done`. Answer `y` or `n` to "Rush order?". |
| `3` Complete next order | Removes the next order: the oldest rush order if there is one, otherwise the oldest regular order. |
| `0` Exit | Quits the program. |

Bad input never crashes the app:
- Non-numbers at the menu or the quantity prompt ask again.
- An item name that is blank or has no letter (`123`, `!!!`) is rejected before
  the quantity is asked for. `7Up` and `2 burgers` are fine.
- A quantity of 0 or less shows an error and asks for that item again. Items
  already entered are kept.
- An empty order is rejected and uses no order ID.
- Anything other than y/n at the rush prompt asks again.
- Completing when nothing is waiting shows "No orders waiting."

## Compile and run the tests

There are 61 tests. They use only the `model` package: no view, controller, or
`Scanner` is created.

**In Eclipse:** right-click the `test` folder and choose *Run As > JUnit Test*.

**From the command line:** download `junit-platform-console-standalone-1.10.2.jar`
from [Maven Central](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/),
save it as `lib/junit.jar`, then run:

```
javac -d bin -cp lib/junit.jar src/model/*.java test/model/*.java
java -jar lib/junit.jar execute --class-path bin --scan-class-path
```

It runs both the JUnit 4 and JUnit 5 tests.

## Project layout

| Package      | Classes |
|--------------|---------|
| `model`      | `QueueInterface<T>`, `LinkedQueue<T>`, `EmptyQueueException`, `OrderItem`, `Order`, `OrderQueueListener`, `OrderManager` |
| `view`       | `QueueBiteView` |
| `controller` | `QueueBiteController`, `QueueBiteApp` |
| `test/model` | `LinkedQueueTest`, `OrderItemTest`, `OrderTest`, `OrderManagerTest`, `RecordingListener` |

## What changed since Deliverable 4

- **Order ID limit:** `placeOrder` throws `IllegalStateException` once IDs run
  out, and the controller shows the message.
- **Separate snapshots:** each listener gets its own array, so one listener
  can't alter what another sees.
- **Item names need a letter.** Our spec gave two different rules. We use the
  stricter one, which also rejects names like `!!!`. The rule stays in the model
  (`OrderItem.validateName`), and the controller calls it before asking for a
  quantity.
- **Error messages** for a rejected order now come from the model.
- **Eight new tests** cover these changes and longer queue sequences.

## Stretch goals

- **Done:** the rush lane (also our Deliverable 4 change feature) and a queue
  that can be swapped behind `QueueInterface<T>`.
- **Dropped:** priority scores with mid-chain insertion, the "realtime stream"
  of orders, and completed-order history.

## Known limitations

- "done" can't be ordered as an item name, because it ends the order.
- An order can't be switched between rush and regular after it's placed.

---

## Deliverable 4 reflection

### How did our design absorb the change?

The rush lane touched exactly the four classes we predicted in Deliverable 3:

| Class | Predicted | Actual change |
|-------|-----------|---------------|
| `Order` (model) | Change | Added a `rush` field, `isRush()`, and a 3-argument constructor. The 2-argument constructor still makes a regular order. |
| `OrderManager` (model) | Change | Added a second queue for rush orders and `placeOrder(items, rush)`. `completeNextOrder()` serves rush first, and the snapshot lists rush orders, then regular ones. |
| `QueueBiteController` (controller) | Change | Asks "Rush order?" after the items and passes the answer to `placeOrder`. |
| `QueueBiteView` (view) | Change | Added `readYesNo()` and the `[RUSH]` tag. |
| `LinkedQueue`, `QueueInterface`, `OrderItem`, `OrderQueueListener`, `EmptyQueueException`, `QueueBiteApp` | No change | No change for the feature. `LinkedQueue` and `QueueInterface` were changed separately, as MVP cleanup (see below). |

**What matched:** everything on the prediction list. A second lane really was
just a second instance of the same `LinkedQueue`. `EmptyQueueException` still
works without changes: when both lanes are empty, the regular lane's
`dequeue()` throws it.

**What surprised us:**
- **Queue positions needed no change at all.** The model builds the snapshot in
  serving order (rush first), so the view's existing "position in line" numbers
  are automatically correct.
- **`QueueInterface` and `LinkedQueue` did change, but not because of the
  feature.** We turned `QueueInterface` into a real interface and cleaned up
  `LinkedQueue` as part of the MVP cleanup from our Deliverable 3 to-do list.
  After that, `OrderManager` could hold both lanes as `QueueInterface<Order>`
  by changing only the two field types.
- **The exit option also changed the controller and view.** That was Deliverable
  3 cleanup, not the rush feature.

### Did the change cross the model/view line?

Only in the expected direction. The view learned one new thing about the model:
the read-only getter `Order.isRush()`, which it uses to print the tag. It still
has no reference to `OrderManager` or `LinkedQueue`, and the observer interface
(`ordersChanged(Order[])`) didn't change. The serving rule ("rush first") lives
only in `OrderManager`, so neither the view nor the controller knows about it.
The controller learned one new method signature, `placeOrder(items, rush)`. The
model still imports nothing from `view` or `controller`, and all its tests still
run with only a `RecordingListener`.

### What changed from our Deliverable 3 plan?

- **`QueueInterface<T>` uses `toList()`, not `toArray()`.** We planned a
  `toArray()` snapshot, but a generic method can't easily create a `T[]` in
  Java. `toList()` returns a new list, so changing it still doesn't change the
  queue.
- **Ruben's null test was flipped.** `LinkedQueueTest` first recorded the old
  behavior (null accepted). Once `enqueue(null)` started throwing, as the spec
  says, the test was changed to expect `IllegalArgumentException`. We also
  added a test that uses the queue only through `QueueInterface`.
- **We kept the old `placeOrder(items)`** as an overload that makes a regular
  order. That way none of the Deliverable 3 tests had to change.
- **The rush question is only asked when the order has items.** An empty order
  goes straight to the model, which rejects it, so the user isn't asked about
  rush for nothing.
- **Tests now mix JUnit 4 and JUnit 5.** `LinkedQueueTest` uses JUnit 5, so we
  switched the project to Eclipse's JUnit 5 library, which still runs the JUnit
  4 tests. We also gave `LinkedQueueTest` its missing `@Test` import and
  `@BeforeEach` annotation, and replaced `List.of` with `Arrays.asList` because
  the project targets Java 8.

---

## Attribution

"Assigned to" is the split planned in our spec. "Who worked on it and how" is
what was actually done.

| Class / test file | Assigned to | Who worked on it and how |
|---|---|---|
| `QueueInterface<T>` | Ruben | Ruben wrote the first version and made it generic. Claude Code, prompted by Krishanth, turned it into an interface |
| `LinkedQueue<T>` | Ruben | Ruben wrote the first version. Claude Code, prompted by Krishanth, added the empty-queue and null checks and made it singly linked |
| `EmptyQueueException` | Ruben | Written by Claude Code, prompted by Krishanth |
| `LinkedQueueTest` | Ruben | Ruben wrote most of it. Claude Code, prompted by Krishanth, fixed the setup, changed the null test, and added three tests |
| `OrderItem` | Adarsh | Written by Claude Code, prompted by Krishanth |
| `Order` | Adarsh | Written by Claude Code, prompted by Krishanth |
| `OrderQueueListener` | Adarsh | Written by Claude Code, prompted by Krishanth |
| `OrderItemTest` | Adarsh | Written by Claude Code, prompted by Krishanth |
| `OrderTest` | Adarsh | Written by Claude Code, prompted by Krishanth |
| `OrderManager` | Elsie | Written by Claude Code, prompted by Krishanth |
| `QueueBiteApp` | Elsie | Ruben created the empty class. The rest was written by Claude Code, prompted by Krishanth |
| `RecordingListener` | Elsie | Written by Claude Code, prompted by Krishanth |
| `OrderManagerTest` | Elsie | Written by Claude Code, prompted by Krishanth |
| `QueueBiteView` | Krishanth | Ruben created the empty class. The rest was written by Claude Code, prompted by Krishanth |
| `QueueBiteController` | Krishanth | Written by Claude Code, prompted by Krishanth |

### GenAI note

**Since Deliverable 4:** Claude Code (Anthropic) suggested the final changes
after checking the code against the assignment. It then wrote everything listed
under "What changed since Deliverable 4", including the tests, and updated this
README. It also drafted `writeups/krishanth.md` and made templates with
project facts for the other writeups.

**Earlier deliverables:** Claude Code wrote most of the code and tests from our
spec, as the table shows, and drafted the README, including the Deliverable 4
reflection.

**Checking:** Claude Code ran all 61 tests, which passed, and ran the app with
scripted input covering the bad-input cases above.
