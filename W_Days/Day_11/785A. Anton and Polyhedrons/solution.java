/*
Problem: 785A. Anton and Polyhedrons
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/785/A

Approach:
Count the number of faces for each polyhedron based on its name:
- Icosahedron = 20
- Cube = 6
- Tetrahedron = 4
- Octahedron = 8
- Dodecahedron = 12

Add the faces and print the total.

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        int count = 0;

        for (int i = 0; i < t; i++) {

            String s = sc.next();

            if (s.charAt(0) == 'I') {
                count += 20;
            }
            else if (s.charAt(0) == 'C') {
                count += 6;
            }
            else if (s.charAt(0) == 'T') {
                count += 4;
            }
            else if (s.charAt(0) == 'O') {
                count += 8;
            }
            else {
                count += 12;
            }
        }

        System.out.println(count);
    }
}