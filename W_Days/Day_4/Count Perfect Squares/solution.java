/*
Problem: Count Perfect Squares
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/count-perfect-squares/1

Approach:
Traverse from 1 to n-1.
For each number i, check whether i*i is less than n.
If it is, increment the count.
Stop when i*i becomes greater than or equal to n.

Time Complexity: O(sqrt(n))
Space Complexity: O(1)
*/

class Solution {
    static int countSquares(int n) {
        // code here
        int count=0;
        for(int i=1;i<n;i++){
            if((i*i)<n){
                count++;
            }
            else{
                break;
            }
        }

        return (count);
    }
}