# Singly linked list

[Java example](SinglyLinkedList.java) · [Topic index](../README.md)

A singly linked node holds an integer and a `next` reference. `head` points to the first node and `tail` points to the last. The final node's `next` is `null`. An empty list has both endpoints set to `null`.

```text
head                   tail
  |                      |
  v                      v
 [10] -----> [20] -----> [30] -----> null
```

Follow `next` from `head` to visit each node. With a `tail` reference, `addLast` can append directly. `deleteLast` still walks from `head` to find the node whose `next` points to `tail`. Insertion at index `i > 0` walks to index `i - 1`, links the new node to the old successor, then links the predecessor to the new node.

## Dry run for both deletion methods

Start each method with its own list `10 -> 20 -> 30 -> 40 -> null` and delete `30`. Both methods handle a matching head separately.

| Step | `delete(30)` with two pointers | `deleteSinglePointer(30)` with one pointer |
| --- | --- | --- |
| First candidate | `previous = [10]`, `current = [20]`. Check `current.data`. | `current = [10]`. Check `current.next.data` at `[20]`. |
| Advance | `previous = [20]`, `current = [30]`. | `current = [20]`. Its next node holds `30`. |
| Relink | `previous.next = current.next` links `[20]` to `[40]`. | `current.next = current.next.next` links `[20]` to `[40]`. |
| Result | `10 -> 20 -> 40 -> null` | `10 -> 20 -> 40 -> null` |

If the matching node was `tail`, its predecessor becomes the new `tail`. The one-pointer method detects this when its new `current.next` is `null`.

To reverse the list, save the original `current.next`, point `current.next` to `previous`, then advance both references. `previous` starts as `null`, so the old head becomes the tail with a `null` successor.

## Complexity

| Operations | Worst-case time | Why |
| --- | --- | --- |
| `addFirst`, `addLast`, `deleteFirst`, `isEmpty`, `clear` | O(1) | Direct access to the endpoints |
| `addAtIndex`, `deleteLast` | O(n) | Find a predecessor |
| `delete`, `deleteSinglePointer`, `contains` | O(n) | Search from the head until a match or the end |
| `size`, `reverse`, `print` | O(n) | Walk through every node |

The list uses O(n) node storage. Each operation uses O(1) auxiliary space.

## Edge cases

- In an empty list, both deletion methods return `false`. Reversal leaves the list empty.
- Deleting the only node clears both endpoints. Deleting a tail in a longer list leaves the new tail's `next` equal to `null`.
- Given `10 -> 20 -> 20`, either deletion method removes only the first `20`.
- Index `0` prepends, index `size()` appends, and negative indices or indices greater than the size return `false`.

## Run it

```sh
javac -d out lessons/linked-lists/SinglyLinkedList.java
printf '4\n10\n20\n30\n40\n' | java -cp out SinglyLinkedList
```

Look for `10 -> 15 -> 20 -> 40 -> null` after two-pointer deletion, `10 -> 15 -> 40 -> null` after single-pointer deletion, and `40 -> 15 -> 10 -> null` after reversal.
