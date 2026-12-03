# Java DSA Classroom

A growing set of classroom lessons on data structures and algorithms in Java. Each lesson pairs a runnable Java example with diagrams, a dry run, time and space costs, and edge cases.

Start with the [topic index](lessons/README.md). The linked-list lessons build from singly linked nodes to lists that can be traversed in both directions and wrap around at the ends.

## Run the linked-list examples

You need a Java Development Kit (JDK) with `javac` on your path. These examples were verified on JDK 21 and use only the Java standard library.

From the repository root, compile all four programs.

```sh
javac -d out lessons/linked-lists/*.java
```

Run any of these commands. Each program reads a non-negative node count followed by that many Java `int` values, then runs the operations in order.

```sh
java -cp out SinglyLinkedList
java -cp out DoublyLinkedList
java -cp out CircularSinglyLinkedList
java -cp out CircularDoubly
```

Try entering `4`, then `10`, `20`, `30` and `40`. You can also pipe the input into a program.

```sh
printf '4\n10\n20\n30\n40\n' | java -cp out CircularDoubly
```

| Program | Forward traversal after reversal | Size before reversal |
| --- | --- | --- |
| `SinglyLinkedList` | `40 -> 15 -> 10 -> null` | 3 |
| `DoublyLinkedList` | `40 -> 20 -> 15 -> 10 -> null` | 4 |
| `CircularSinglyLinkedList` | `40 -> 20 -> 15 -> 10 -> HEAD` | 4 |
| `CircularDoubly` | `40 -> 20 -> 15 -> 10 -> HEAD` | 4 |

The singly linked demo deletes `20` with its second deletion method after deleting `30` with its first. The demos expect valid integer input. Enter `0` to start with an empty list.

See [Adding a lesson](CONTRIBUTING.md) for the structure to use when a new classroom topic is complete.
