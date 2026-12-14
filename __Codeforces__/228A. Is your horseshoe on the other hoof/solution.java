/*
Problem: 228A. Is your horseshoe on the other hoof?
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/228/A

Approach:
Read the four horseshoe colors and sort the array.
Count the number of adjacent equal elements.
This gives the number of duplicate colors that need to be replaced.

Time Complexity: O(1) - sorting a fixed-size array
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[4];

        int sum = 0;

        for (int i = 0; i < 4; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        Arrays.sort(arr);

        int count = 0;

        for (int i = 0; i < 3; i++) {
            if (arr[i] == arr[i + 1]) {
                count++;
            }
        }

        System.out.println(count);
    }
}