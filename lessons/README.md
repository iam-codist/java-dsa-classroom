# Topic index

[Classroom home and run commands](../README.md)

## Linked lists

Read in order if the topic is new to you. Every implementation keeps both a `head` and a `tail`. The node fields determine how you can move through the list. The endpoint links determine when a traversal stops.

| Lesson | Runnable Java example | Endpoint links when non-empty |
| --- | --- | --- |
| [Singly linked list](linked-lists/singly-linked-list.md) | [SinglyLinkedList.java](linked-lists/SinglyLinkedList.java) | `tail.next == null` |
| [Doubly linked list](linked-lists/doubly-linked-list.md) | [DoublyLinkedList.java](linked-lists/DoublyLinkedList.java) | `head.prev == null` and `tail.next == null` |
| [Circular singly linked list](linked-lists/circular-singly-linked-list.md) | [CircularSinglyLinkedList.java](linked-lists/CircularSinglyLinkedList.java) | `tail.next == head` |
| [Circular doubly linked list](linked-lists/circular-doubly-linked-list.md) | [CircularDoubly.java](linked-lists/CircularDoubly.java) | `head.prev == tail` and `tail.next == head` |

| Operation | Singly | Doubly | Circular singly | Circular doubly |
| --- | --- | --- | --- | --- |
| Add at either end, delete first | O(1) | O(1) | O(1) | O(1) |
| Delete last | O(n) | O(1) | O(n) | O(1) |
| Insert at index, delete by value, search, count, reverse | O(n) | O(n) | O(n) | O(n) |
| Forward traversal | O(n) | O(n) | O(n) | O(n) |
| Backward traversal | — | O(n) | — | O(n) |
| Check whether empty, clear | O(1) | O(1) | O(1) | O(1) |

The table shows worst-case time. Each list stores O(n) nodes. Each operation uses O(1) auxiliary space.

### Linked-list interview practice

| Difficulty | Problem | Runnable Java example |
| --- | --- | --- |
| Easy | [Merge two sorted lists](linked-lists/interview/merge-two-sorted-lists.md) | [MergeTwoSortedLists.java](linked-lists/interview/MergeTwoSortedLists.java) |

[Adding a classroom topic](../CONTRIBUTING.md)
