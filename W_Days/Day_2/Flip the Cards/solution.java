/*
Problem: Flip the Cards
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/FLIPCARDS

Approach:
For each test case, read l and x.

If x is 0, no flips are required.
If x equals l, no flips are required.

Otherwise, calculate the absolute difference between l and x.
The minimum number of flips is the smaller of x and |l - x|.

Print the minimum number of flips required.

Time Complexity: O(1) per test case
Space Complexity: O(1)
*/

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        // your code goes here

        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        while(n--){

            int l=sc.nextInt();

            int x=sc.nextInt();

            if(x==0){
                System.out.println(0);
                continue;
            }

            if(l-x==0 || x-l==0){
                System.out.println(0);
                continue;
            }

            int p=Math.abs(l-x);

            if(p>x){
                System.out.println(x);

            }
            else{
                System.out.println(p);

            }
        }
    }
}