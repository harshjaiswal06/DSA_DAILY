/*
Problem: Simple Interest
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/simple-interest3457/1

Approach:
Use the Simple Interest formula:

SI = (P * R * T) / 100

Format the result to 2 decimal places using String.format().

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p = sc.nextInt();
        int r = sc.nextInt();
        int t = sc.nextInt();

        // Calculate simple interest
        double ans = (double) (p * r * t) / 100.00;

        String h = String.format("%.2f", ans);

        System.out.println(h);
    }
}