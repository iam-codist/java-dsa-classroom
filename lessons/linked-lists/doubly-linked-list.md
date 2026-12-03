# Doubly linked list

[Java example](DoublyLinkedList.java) · [Topic index](../README.md)

Each node holds an integer and two references, `next` and `prev`. Forward traversal follows `next` from `head`. Backward traversal follows `prev` from `tail`. At the ends, `head.prev` and `tail.next` are both `null`.

```text
          head                tail
            |                   |
            v                   v
null <--- [10] <---> [20] <---> [30] ---> null
```

In the diagram, right arrows follow `next` and left arrows follow `prev`. Inserting between two nodes sets both links on the new node and updates one link on each neighbor. `deleteLast` can use `tail.prev` to reach the second-last node directly.

## Dry run for deleting a middle node

Start with the list above and call `delete(20)`.

| Step | Change |
| --- | --- |
| Find the first match | `current` reaches `[20]`. Its `prev` is `[10]` and its `next` is `[30]`. |
| Repair the forward link | `current.prev.next = current.next` makes `[10].next` point to `[30]`. |
| Repair the backward link | `current.next.prev = current.prev` makes `[30].prev` point to `[10]`. |
| Check the result | Forward is `10 -> 30 -> null`. Backward is `30 -> 10 -> null`. |

For reversal, save each node's old `next`, swap the two links, and continue via the saved reference. After every node has been visited, swap `head` and `tail`.

## Complexity

| Operations | Worst-case time | Why |
| --- | --- | --- |
| `addFirst`, `addLast`, `deleteFirst`, `deleteLast`, `isEmpty`, `clear` | O(1) | The endpoints and their neighbors are directly accessible |
| `addAtIndex`, `delete`, `contains` | O(n) | Walk from the head to locate a position or value |
| `size`, `reverse`, `printForward`, `printBackward` | O(n) | Visit every node |

The list uses O(n) node storage with two link fields per node. Each operation uses O(1) auxiliary space.

## Edge cases

- When removing the only node, both endpoints become `null`. Either print method then prints `null`.
- Removing the head clears the new head's `prev`. Removing the tail clears the new tail's `next`.
- Index `size()` appends. A negative or oversized index returns `false`. Deletion also returns `false` if the value is absent and removes only the first match when duplicates exist.

## Run it

```sh
javac -d out lessons/linked-lists/DoublyLinkedList.java
printf '4\n10\n20\n30\n40\n' | java -cp out DoublyLinkedList
```

The initial forward order is `10 -> 20 -> 30 -> 40 -> null` and the initial backward order is `40 -> 30 -> 20 -> 10 -> null`. After the demo's edits and reversal, forward order is `40 -> 20 -> 15 -> 10 -> null`.
