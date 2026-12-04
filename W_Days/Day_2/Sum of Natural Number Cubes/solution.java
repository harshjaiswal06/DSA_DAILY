/*
Problem: Sum of Natural Number Cubes
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/sum-of-series2811/1

Approach:
Initialize sum to 0.
Traverse from n down to 1 and add the cube of each number to sum.
Return the final sum.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    int sumOfSeries(int n) {
        // code here
        int sum=0;

        while(n>0){

            sum+=(int)Math.pow(n,3);
            n-=1;
        }

        return(sum);
    }
}