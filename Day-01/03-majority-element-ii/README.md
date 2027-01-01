# Majority Element II (Day 1)

Find every value that appears **more than n/3 times** in an array.

Example: `[1, 1, 1, 3, 3, 2, 2, 2]` gives `1` and `2`.

## Approach

| Way | Idea | Time | Extra space |
|---|---|---|---|
| 1. HashMap | Count each value, keep the ones above n/3 | O(n) average | O(n) |
| 2. Boyer-Moore, two candidates | Vote for two values, then count them again | O(n) | O(1) |

## Notes

- At most two values can appear more than n/3 times.
- The second count is needed, because no answer is promised.
- Check "is it one of the two candidates?" before giving an empty slot a new value.

## Revision points

1. Two candidates, two counts.
2. No match and no empty slot: lower both counts.
3. Always verify with a second pass.

Java code: coming today.
