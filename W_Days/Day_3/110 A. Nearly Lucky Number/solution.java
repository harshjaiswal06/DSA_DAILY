/*
Problem: 110A. Nearly Lucky Number
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/110/A

Approach:
Traverse each digit of the given number.
Count the digits that are either 4 or 7.

After counting, check whether the count itself is a lucky number
(4 or 7). If it is, print "YES"; otherwise, print "NO".

Time Complexity: O(d) - where d is the number of digits in n.
Space Complexity: O(1)
*/

import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        long n=sc.nextLong();

        long count=0;

        while(n>0){

            long d=(n)%10;

            if(d==4 || d==7){
                count++;
            }
            n=n/10;
        }

        if(count==4 || count==7 ){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}