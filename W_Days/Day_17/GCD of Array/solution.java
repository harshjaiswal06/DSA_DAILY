/*
Problem: GCD of Array
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/gcd-of-array0614/1

Approach:
Sort the array and check each element against all other
elements using the recursive GCD helper function.

Time Complexity: O(n² * log(max(arr)))
Space Complexity: O(log(max(arr))) - recursion stack
*/

import java.util.*;

class Solution {
    public int gcd(int arr[]) {
        // code here

        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (gcd(Math.max(arr[i], arr[j]), Math.min(arr[i], arr[j])) == true) {
                    count++;
                }
            }

            if (count == arr.length) {
                return arr[i];
            }
        }

        return -1;
    }

    public boolean gcd(int a, int b) {

        if (b == 0) {
            return true;
        }

        return gcd(b, a % b);
    }
}