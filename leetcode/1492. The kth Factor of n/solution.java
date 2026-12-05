/*
Problem: 1492. The kth Factor of n
Platform: LeetCode
Problem Link: https://leetcode.com/problems/the-kth-factor-of-n/

Approach:
Find all factors of n by checking every integer from 1 to n.

Store each factor in an ArrayList.
Since the factors are added in ascending order, the kth factor
is available at index k-1.

If k is greater than the total number of factors, return -1.

Time Complexity: O(n)
Space Complexity: O(n) - for storing factors
*/

class Solution {
    public int kthFactor(int n, int k) {

        ArrayList<Integer>arr=new ArrayList<>();

        int i=1;

        while(i<=n){

            if(n%i==0){

                arr.add(i);

            }

            i++;
        }

        if(k>arr.size()){

            return -1;

        }
     return arr.get(k-1);
    }
}