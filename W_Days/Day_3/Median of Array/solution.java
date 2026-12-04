/*
Problem: Median of Array
Platform: GeeksforGeeks
Problem Link: https://www.geeksforgeeks.org/problems/find-the-median0527/1

Approach:
Sort the array first.

If the number of elements is odd, return the middle element using index n/2.
If the number of elements is even, calculate the average of the two middle elements.

Time Complexity: O(n log n)
Space Complexity: O(1) - auxiliary space
*/

class Solution {
    public double findMedian(int[] arr) {
        // Code here.
        int n=arr.length;

        Arrays.sort(arr);

        if(n%2!=0)return arr[n/2];

        int f=(n/2)-1;

        int f2=(n/2);

        double sum=(arr[f]+arr[f2])/2.0;

        return (sum);
    }
}