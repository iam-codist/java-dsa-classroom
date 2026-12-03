# Circular doubly linked list

[Java example](CircularDoubly.java) · [Topic index](../README.md)

Each node holds an integer, `next` and `prev`. In a non-empty list, the tail's `next` points to the head and the head's `prev` points to the tail.

```text
 head                       tail
   |                          |
   v                          v
  [10] <------> [20] <------> [30]

  next across the ends: [30] -> [10]
  prev across the ends: [10] -> [30]
```

Forward traversal starts at `head` and follows `next` until it returns to `head`. Backward traversal starts at `tail` and follows `prev` until it returns to `tail`. Both use a `do-while` after checking for an empty list. With one node, both references point to that same node and each traversal prints it once.

Adding at either end joins the new node to the old head and tail, then moves the appropriate endpoint. Removing an endpoint with more than one node moves that endpoint and reconnects the two ends.

## Dry run for deleting the head by value

With the list above, call `delete(10)`.

| Step | Change |
| --- | --- |
| First check | `current` is `[10]`, with predecessor `[30]` and successor `[20]`. |
| Reconnect neighbors | `[30].next` becomes `[20]` and `[20].prev` becomes `[30]`. |
| Move the endpoint | `head` becomes `[20]`. `tail` stays at `[30]`. |
| Check both directions | Forward is `20 -> 30 -> HEAD`. Backward is `30 -> 20 -> TAIL`. |

To reverse the result, visit both nodes along their original `next` references, swapping `prev` and `next` at each node. Then swap the endpoints. The new head is `[30]` and the new tail is `[20]`. For a three-node list, you can see the link changes directly. In `10 -> 20 -> 30 -> HEAD`, `[20].next` changes from `[30]` to `[10]` and `[20].prev` changes from `[10]` to `[30]`.

## Complexity

| Operations | Worst-case time | Why |
| --- | --- | --- |
| `addFirst`, `addLast`, `deleteFirst`, `deleteLast`, `isEmpty`, `clear` | O(1) | The endpoints and their neighbors are directly accessible |
| `addAtIndex`, `delete`, `contains` | O(n) | Search from the head for a position or first match |
| `size`, `reverse`, `printForward`, `printBackward` | O(n) | Complete one lap |

The list uses O(n) node storage with two link fields per node. Each operation uses O(1) auxiliary space.

## Edge cases

- An empty list has both endpoints set to `null`. A non-empty list always has both wraparound links.
- Deleting a sole node clears both endpoints. In a two-node list, deleting either endpoint makes both links on the remaining node point to itself.
- A missing value returns `false` after one lap. With duplicates, deletion removes the first match found from the head.
- Index `0` prepends and index `size()` appends. A negative or oversized index returns `false`.

## Run it

```sh
javac -d out lessons/linked-lists/CircularDoubly.java
printf '4\n10\n20\n30\n40\n' | java -cp out CircularDoubly
```

After the demo's edits and reversal, look for `40 -> 20 -> 15 -> 10 -> HEAD` forward and `10 -> 15 -> 20 -> 40 -> TAIL` backward.
