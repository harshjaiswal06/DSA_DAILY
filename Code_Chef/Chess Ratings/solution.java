/*
Problem: Chess Ratings
Platform: CodeChef
Problem Link: https://www.codechef.com/problems/CHESRAT

Approach:
For every test case, read the current rating (x) and target rating (y).

Each win increases the rating by 8 points.
Keep increasing x by 8 until it becomes greater than or equal to y.
Count the number of wins required.

If x is already equal to y, print 0.

Time Complexity: O((y-x)/8) per test case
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

        int t=sc.nextInt();

        while(t-->0){

            int x=sc.nextInt();

            int y=sc.nextInt();

            int count=0;

            if(x==y){
                System.out.println(0);
                continue;
            }

            else {
                while(x<y){
                    x+=8;
                    count++;
                }
            }
            System.out.println(count);
        }

    }
}