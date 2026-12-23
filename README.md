# Java Lab

A collection of Java practice programs for data structures and algorithms.

## Programs

| File | Topic | Notes |
| --- | --- | --- |
| `Main.java` | Doubly linked list | Builds a list and traverses it forward. |
| `MergeSort.java` | Divide and conquer | Sorts an integer array using merge sort. |

## Run a program

Install a JDK, then run:

```bash
javac MergeSort.java
java MergeSort
```

Expected output:

```text
[3, 9, 10, 27, 38, 43, 82]
```

## Merge sort complexity

- Best, average, and worst-case time: **O(n log n)**
- Auxiliary space: **O(n)**
- The implementation is stable because equal elements are taken from the left half first.
