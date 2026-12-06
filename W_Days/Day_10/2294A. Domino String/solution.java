/*
Problem: 2294A. Domino String
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/2294/A

Approach:
Use StringBuilder to modify the string.

Traverse the string from right to left.
If two adjacent characters are different:
1. Delete the current character.
2. Reset the loop index to the end of the updated string.

Repeat until no more deletions are possible.

Finally, print the length of the remaining string.

Time Complexity: O(n^2) - due to character deletion and repeated traversal.
Space Complexity: O(n) - for StringBuilder.
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc=new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            String s = sc.next();

            StringBuilder sb = new StringBuilder(s);

            for (int i = sb.length() - 1; i > 0;i--) {

                if (sb.charAt(i) != sb.charAt(i - 1)) {
                    sb.deleteCharAt(i);

                    i=sb.length();
                } 


            }
          System.out.println(sb.length());
        }
    }
}