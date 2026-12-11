/*
Problem: 2295A Keys & Lock
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/2295/A

Approach:
Read the array and store elements whose remainder
when divided by 3 is not equal to 2.
Sort the answer array and print the smallest valid element.
If no valid element exists, print -1.

Time Complexity: O(n log n) per test case
Space Complexity: O(n)
*/

```java
import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int[] ans = new int[n];
            int p = 0;
            int j = 1;

            Arrays.fill(ans, Integer.MAX_VALUE);

            for (int i = 0; i < n; i++) {

                if (arr[i] % 3 != 2) {
                    ans[p] = arr[i];
                    p++;
                }
            }

            Arrays.sort(ans);

            System.out.println(ans[0] == Integer.MAX_VALUE ? -1 : ans[0]);
        }
    }
}