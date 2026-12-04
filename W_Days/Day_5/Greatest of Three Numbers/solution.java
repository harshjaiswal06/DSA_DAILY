/*
Problem: Greatest of Three Numbers
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/greatest-of-three-numbers2520/1

Approach:
Initialize max with a.
Compare b and c with the current maximum.
If b is greater, update max to b.
Otherwise, if c is greater, update max to c.
Finally, print the greatest number.

Time Complexity: O(1)
Space Complexity: O(1)
*/

import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // code here
        int max=a;

        if(b>max){
            max=b;
        }
        else if (c>max){
            max=c;
        }
        System.out.print(max);
    }
}