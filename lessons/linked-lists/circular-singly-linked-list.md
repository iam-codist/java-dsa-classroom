# Circular singly linked list

[Java example](CircularSinglyLinkedList.java) · [Topic index](../README.md)

A node holds an integer and a `next` reference. In a non-empty list, `tail.next` points back to `head`. In a one-node list, `head` and `tail` point to that node, and the node points to itself.

```text
 head                       tail
   |                          |
   v                          v
  [10] -------> [20] -------> [30]
   ^                          |
   |___________ next _________|
```

Once you know the list is non-empty, start at `head` and process one node before checking whether you came back. A `do-while (current != head)` loop does exactly that. The comparison uses node references, so duplicate values do not stop a traversal early. For indexed insertion, encountering `head` again before finding the predecessor signals an oversized index.

## Dry run for deleting by value

Start with `10 -> 20 -> 30 -> HEAD`. Call `delete(50)`. The first pair is `previous = tail` and `current = head` so the predecessor is already available if the head matches.

| Iteration | `previous` | `current` checked | `current` after advancing | Continue? |
| --- | --- | --- | --- | --- |
| 1 | 30 | 10 | 20 | Yes |
| 2 | 10 | 20 | 30 | Yes |
| 3 | 20 | 30 | 10 (head) | No. Return `false`. |

For `delete(30)`, the third iteration finds the match. `previous.next = current.next` connects `[20]` to `[10]`. Then `tail` moves to `[20]` and `tail.next` points to `head`. The traversal becomes `10 -> 20 -> HEAD`.

Reversal starts with `previous = tail` and uses the saved original `next` to finish one lap. From `10 -> 20 -> 30 -> HEAD`, the method sets `10.next = 30`, `20.next = 10` and `30.next = 20` in that order. The old tail is the new head, and the old head is the new tail.

## Complexity

| Operations | Worst-case time | Why |
| --- | --- | --- |
| `addFirst`, `addLast`, `deleteFirst`, `isEmpty`, `clear` | O(1) | The endpoints are directly accessible |
| `addAtIndex`, `deleteLast` | O(n) | Walk around the ring to find a predecessor |
| `delete`, `contains` | O(n) | Search at most one full lap |
| `size`, `reverse`, `print` | O(n) | Visit each node once |

The list uses O(n) node storage. Each operation uses O(1) auxiliary space.

## Edge cases

- Empty methods check `head == null` before walking the ring. `print` shows `List is empty`.
- Removing a sole node sets both endpoints to `null`. Reversing a sole node preserves its self-link.
- Index `size()` appends. An index larger than the size returns `false` when the walk wraps. A negative index returns `false` immediately.
- Removing the head or tail preserves `tail.next == head`. Duplicate values are allowed and deletion removes the first match encountered from the head.

## Run it

```sh
javac -d out lessons/linked-lists/CircularSinglyLinkedList.java
printf '4\n10\n20\n30\n40\n' | java -cp out CircularSinglyLinkedList
```

The first traversal prints `10 -> 20 -> 30 -> 40 -> HEAD`. After the demo's edits and reversal, it prints `40 -> 20 -> 15 -> 10 -> HEAD`.
