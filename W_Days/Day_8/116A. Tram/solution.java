/*
Problem: 116A. Tram
Platform: Codeforces
Problem Link: https://codeforces.com/problemset/problem/116/A

Approach:
Track the number of passengers inside the tram after each stop.

At every stop:
1. Subtract the number of passengers exiting.
2. Add the number of passengers entering.
3. Update the maximum number of passengers inside the tram.

Finally, print the maximum capacity required.

Time Complexity: O(n)
Space Complexity: O(n) - for the two arrays
*/

import java.util.*;

public class Main{
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        int [] arr=new int[n];

        int [] arr2=new int [n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            arr2[i]=sc.nextInt();
        }

        int sum=0;

        int ultimate=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){

            sum=sum-arr[i];
            sum=sum+arr2[i];

            ultimate=Math.max(sum,ultimate);

        }

        System.out.println(ultimate);
    }
}