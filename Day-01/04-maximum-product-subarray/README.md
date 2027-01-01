# Maximum Product Subarray (Day 1)

Find the largest product of a subarray (numbers next to each other in the array).

Example: `[-2, 3, -4]` gives `24`, because two minus signs make a plus.

## Approach

| Way | Idea | Time | Extra space |
|---|---|---|---|
| 1. Every subarray | Keep a running product from each start point | O(n²) | O(1) |
| 2. Max and min | Track the largest and smallest product ending here | O(n) | O(1) |
| 3. Prefix and suffix | Multiply from both ends, restart after a zero | O(n) | O(1) |

## Notes

- A very small (negative) product can become the largest after one more minus number.
- A zero ends the current product. Start again after it.

## Revision points

1. Keep both `max` and `min`.
2. A negative number swaps their roles.
3. Start `max`, `min` and `best` with the first element.

Java code: coming today.
