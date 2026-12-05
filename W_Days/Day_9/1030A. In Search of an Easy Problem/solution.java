/*
Problem: 1030A. In Search of an Easy Problem
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/1030/A

Approach:
Read the number of people and calculate the sum of their opinions.

If the sum is greater than 0, at least one person considers the problem hard,
so print "HARD".

Otherwise, print "EASY".

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.*;

public class Main{

  public static void main(String args[]){

    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    long sum=0;

    while(n>0){
      sum+=sc.nextInt();
      n=n-1;
    }

    if(sum>0)System.out.println("HARD");
    else if(sum==0) System.out.println("EASY");
  }
}