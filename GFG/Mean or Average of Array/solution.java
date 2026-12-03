# Mean or Average of Array

| Information | Details |
|---|---|
| Platform | GeeksforGeeks |
| Problem | Mean or Average of Array |
| Difficulty | Basic |
| Topic | Arrays, Mathematics |
| Language | Java |
| Time Complexity | O(n) |
| Space Complexity | O(1) |

## Approach
1. Initialize `sum = 0`.
2. Traverse the array using an enhanced for loop.
3. Add every element to `sum`.
4. Divide the sum by the array length.
5. Apply `Math.floor()` to get the floor of the average.
6. Return the result as an integer.

## Formula

Mean = Floor(Sum of Array Elements / Number of Elements)

## Java Solution

```java
class Solution {
    public static int findMean(int[] arr) {
        int sum = 0;

        for (int i : arr) {
            sum += i;
        }

        double p = Math.floor(sum / (arr.length * (1.0)));

        return (int) p;
    }
}
```

## Key Concepts
- Array Traversal
- Enhanced For Loop
- Arithmetic Mean
- Math.floor()

## Problem Link
[GeeksforGeeks – Mean or Average of Array](https://www.geeksforgeeks.org/problems/mean0021/1)