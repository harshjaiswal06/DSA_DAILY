/*
Problem: 977A. Wrong Subtraction
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/977/A

Approach:
Perform k operations on n.

If the last digit of n is 0, divide n by 10.
Otherwise, decrement n by 1.

Repeat until k operations are completed, then print n.

Time Complexity: O(k)
Space Complexity: O(1)
*/

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);

        int n=sc.nextInt();

        int k=sc.nextInt();

        while(k!=0){

            if((n%10)==0){
                n=n/10;
            }
            else{
                n--;
            }
            k--;
        }

        System.out.println(n);

    }
}