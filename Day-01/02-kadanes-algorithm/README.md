# Kadane's Algorithm (Day 1)

Find the largest sum of a subarray (numbers next to each other in the array).

Example: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]` gives `6`, from `[4, -1, 2, 1]`.

## Approach

| Way | Idea | Time | Extra space |
|---|---|---|---|
| 1. Every subarray | Keep a running sum from each start point | O(n²) | O(1) |
| 2. Kadane | At each number, extend the old subarray or start a new one | O(n) | O(1) |

## Notes

- A negative running sum only makes the next subarray smaller. Drop it.
- All numbers can be negative. Then the answer is the largest single number, not 0.

## Revision points

1. `current = max(num, current + num)`.
2. `best = max(best, current)`.
3. Start `current` and `best` with the first element.

Java code: coming today.
