# Perfect Number

| Information | Details |
|---|---|
| Platform | LeetCode |
| Problem | Perfect Number |
| Problem ID | 507 |
| Difficulty | Easy |
| Topic | Mathematics, Number Theory |
| Language | Java |
| Time Complexity | O(n) |
| Space Complexity | O(1) |

## Approach
1. Initialize `sum = 0`.
2. Iterate from `1` to `num - 1`.
3. Check whether the current number divides `num` completely.
4. If it does, add it to `sum`.
5. If `sum` becomes greater than `num`, return `false` early.
6. Finally, check whether `sum` equals `num`.
7. If both are equal, return `true`; otherwise, return `false`.

## Key Concepts
- Divisibility
- Modulus Operator (`%`)
- Looping
- Early Termination
- Perfect Numbers

## Java Solution

```java
class Solution {
    public boolean checkPerfectNumber(int num) {

        long sum = 0;

        for (int i = 1; i < num; i++) {

            if (num % i == 0) {
                sum += i;
            }

            if (sum > num) {
                return false;
            }
        }

        if (sum == num) {
            return true;
        }

        return false;
    }
}
```

## Example

**Input:** `num = 28`

**Proper divisors:** `1, 2, 4, 7, 14`

**Sum:** `1 + 2 + 4 + 7 + 14 = 28`

**Output:** `true`

## Problem Link
[LeetCode 507 – Perfect Number](https://leetcode.com/problems/perfect-number/)