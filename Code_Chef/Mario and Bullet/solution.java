# Mario and Bullet

| Information | Details |
|---|---|
| Platform | CodeChef |
| Problem | Mario and Bullet |
| Difficulty | Easy |
| Topic | Mathematics, Basic Arithmetic |
| Language | Java |
| Time Complexity | O(1) per test case |
| Space Complexity | O(1) |

## Approach
1. Read the number of test cases.
2. Read three integers: `N`, `N2`, and `N3`.
3. Calculate initial speed using `N2 / N`.
4. If initial speed exceeds `N3`, print `0`.
5. Otherwise, print `N3 - initial_speed`.

## Problem Link
[CodeChef – Mario and Bullet](https://www.codechef.com/problems/MARIOBULLET)

## Java Solution

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int n2 = sc.nextInt();
            int n3 = sc.nextInt();

            int initial_speed = n2 / n;

            if (initial_speed > n3) {
                System.out.println(0);
            } else {
                System.out.println(n3 - initial_speed);
            }
        }

        sc.close();
    }
}
```