# Beautiful Year

| Information | Details |
|---|---|
| Platform | Codeforces |
| Problem | Beautiful Year |
| Problem ID | 271A |
| Difficulty | 800 |
| Topic | Implementation, Brute Force |
| Language | Java |
| Time Complexity | O(k²) per number checked, where k is the number of digits |
| Space Complexity | O(1) |

## Approach
1. Read the given year `n`.
2. Start checking from the next year (`n + 1`).
3. Check whether all digits of the current year are distinct.
4. If any two digits are equal, the year is not beautiful.
5. Keep incrementing the year until a beautiful year is found.
6. Print the first beautiful year.

## Java Solution

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        n = n + 1;

        while (!tt(n)) {
            n += 1;
        }

        if (tt(n) == true)
            System.out.println(n);
    }

    public static boolean tt(int n) {

        int flag = 0;

        while (n > 0) {

            int d = n % 10;
            int p = n / 10;

            while (p > 0) {

                int dk = p % 10;

                if (d - dk == 0) {
                    flag = 1;
                    break;
                }

                p = p / 10;
            }

            if (flag == 1)
                return false;

            n = n / 10;
        }

        return true;
    }
}
```

## Key Concepts
- Digit Extraction (`% 10`)
- Integer Division (`/ 10`)
- Nested While Loops
- Boolean Functions
- Brute Force

## Problem Link
[Codeforces 271A – Beautiful Year](https://codeforces.com/problemset/problem/271/A)