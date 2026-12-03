# Merge two sorted lists

Easy · [Java solution](MergeTwoSortedLists.java) · [Topic index](../../README.md)

## Problem

Given the heads of two singly linked lists sorted in nondecreasing order, merge them by reconnecting their existing nodes and return the head of the result. Keep duplicates. The lists contain integers, can be empty, and do not have cycles or share nodes.

```text
Left     1 -> 3 -> 5 -> null
Right    2 -> 4 -> 6 -> null

Merged   1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
```

## Approach

1. Create a temporary dummy node and set `tail` to it. Keep `left` and `right` at the first unused nodes in their respective lists.
2. While both lists still have a node, attach the smaller of their two current nodes after `tail`. On a tie, take the left node. Advance the pointer for the chosen list, then move `tail` onto the node just attached.
3. When one list is exhausted, attach the other list's remaining chain with one assignment. Its nodes are already in sorted order.
4. Return `dummy.next`, which points at the first real node. If both lists are empty, `dummy.next` is `null`.

The smallest unused value is at one of the two input pointers because each list is sorted. Each iteration extends the finalized prefix with that smallest value. During the loop, only the prefix through `tail` is finalized. `tail.next` may still point to the node's old successor until the next attachment.

### Why return `dummy.next`?

The first time we attach a node, `tail` and `dummy` refer to the same object. Setting `tail.next` also sets that object's `next` field. As the merge continues, `tail` moves forward and `dummy.next` keeps pointing to the head of the result.

```text
dummy -> [1] -> [2] -> [3] -> [4] -> [5] -> [6] -> null
          ^
       dummy.next
```

## Interactive dry run

Start with `1 -> 3 -> 5` and `2 -> 4 -> 6`. Predict the choice, then expand each step in order.

<details>
<summary>Step 1 · Compare 1 and 2</summary>

Attach `1` after the dummy. `left` moves to `3`, `right` stays at `2`, and `tail` moves to `1`.

</details>

<details>
<summary>Step 2 · Compare 3 and 2</summary>

Attach `2` after `1`. `right` moves to `4`. The finalized prefix is `1 -> 2`.

</details>

<details>
<summary>Step 3 · Compare 3 and 4</summary>

Attach `3` after `2`. `left` moves to `5`. The finalized prefix is `1 -> 2 -> 3`.

</details>

<details>
<summary>Step 4 · Compare 5 and 4</summary>

Attach `4` after `3`. `right` moves to `6`. The finalized prefix is `1 -> 2 -> 3 -> 4`.

</details>

<details>
<summary>Step 5 · Compare 5 and 6</summary>

Attach `5` after `4`. `left` becomes `null`, and `right` still points to `6`.

</details>

<details>
<summary>Step 6 · Finish the merge</summary>

Attach the remaining right chain by setting `tail.next = right`. Return `dummy.next`. The result is `1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null`.

</details>

## Test cases

| Left | Right | Expected |
| --- | --- | --- |
| `[1,3,5]` | `[2,4,6]` | `[1,2,3,4,5,6]` |
| `[]` | `[0,2]` | `[0,2]` |
| `[1,2]` | `[]` | `[1,2]` |
| `[]` | `[]` | `[]` |
| `[-2,1,1]` | `[-2,1,3]` | `[-2,-2,1,1,1,3]` |
| `[3,4,5]` | `[1,2]` | `[1,2,3,4,5]` |

## Complexity

Worst-case time is O(m + n) for inputs of lengths `m` and `n`. The loop advances one input pointer per iteration. Auxiliary space is O(1) because the merge uses a dummy node and a constant number of references.

## Run it

From the repository root, compile the program and run the demo. The two input lists are built in `main`. Change the values passed to `list(...)` to try another case.

```sh
javac -d out lessons/linked-lists/interview/MergeTwoSortedLists.java
java -cp out MergeTwoSortedLists
java -cp out MergeTwoSortedLists --test
```

```text
Left list:   1 -> 3 -> 5 -> null
Right list:  2 -> 4 -> 6 -> null
Merged list: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
```