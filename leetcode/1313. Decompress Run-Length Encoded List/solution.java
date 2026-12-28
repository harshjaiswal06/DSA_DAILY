/*
Problem: 1313. Decompress Run-Length Encoded List
Platform: LeetCode
Problem Link: https://leetcode.com/problems/decompress-run-length-encoded-list/

Approach:
Traverse the nums array in pairs.
The first value represents the frequency and the second value
represents the number to be repeated.
Add the number to an ArrayList according to its frequency.
Convert the ArrayList into an integer array and return it.

Time Complexity: O(n + m), where m is the size of the decompressed array
Space Complexity: O(m)
*/

class Solution {
    public int[] decompressRLElist(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0; i < nums.length - 1; i += 2) {
            int j = nums[i];

            int p = nums[i + 1];

            while (j-- > 0) {
                arr.add(p);
            }
        }

        int[] ar = new int[arr.size()];

        for (int i = 0; i < arr.size(); i++) {
            ar[i] = arr.get(i);
        }

        return ar;
    }
}