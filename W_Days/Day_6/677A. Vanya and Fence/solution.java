/*
Problem: 677A. Vanya and Fence
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/677/A

Approach:
Count the number of people whose height is greater than the fence height.
These people require width 2, while the remaining people require width 1.

Calculate the total width using:
2 * count + 1 * one

Time Complexity: O(n)
Space Complexity: O(n) - for the array
*/

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);

        int n=sc.nextInt();

        int max=sc.nextInt();

        int [] arr=new int [n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int count=0;

        for(int i=0;i<n;i++){

            if(arr[i]>max){
                count++;
            }
        }

        int one=n-count;
        System.out.println(2*count+1*one);
    }
}