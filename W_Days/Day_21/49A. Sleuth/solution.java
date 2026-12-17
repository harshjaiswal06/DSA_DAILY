/*
Problem: 49A. Sleuth
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/49/A

Approach:
Remove spaces and convert the input string to lowercase.
Traverse from the end to find the last English letter.
Check whether it is a vowel (a, e, i, o, u, y).

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        if (s.length() == 0) {
            System.out.println("NO");
        } else {
            String ans = s.replace(" ", "");
            ans = ans.toLowerCase();

            int p = 0;
            int k = 1;
            char check = ' ';

            while (k > 0 && p < ans.length()) {
                int y = ans.length() - p - 1;

                if (ans.charAt(y) >= 97 && ans.charAt(y) <= 122) {
                    check = ans.charAt(y);
                    k--;
                    break;
                }
                p++;
            }

            if (vowel(check)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    public static boolean vowel(char check) {
        ArrayList<Character> arr = new ArrayList<>(
            Arrays.asList('a', 'e', 'i', 'o', 'u', 'y')
        );

        return arr.contains(check);
    }
}