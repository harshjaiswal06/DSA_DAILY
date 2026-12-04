/*
Problem: 383. Ransom Note
Platform: LeetCode
Problem Link: https://leetcode.com/problems/ransom-note/

Approach:
First, check if ransomNote is longer than magazine. If it is, return false.

Create two frequency arrays of size 26 to store the frequency of each lowercase letter.
Count the occurrences of characters in both strings.

Compare the frequencies of each character.
If ransomNote requires more occurrences of any character than magazine contains,
return false. Otherwise, return true.

Time Complexity: O(m + n)
Space Complexity: O(1) - fixed-size frequency arrays.
*/

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        if(ransomNote.length()>magazine.length()){
            return false;
        }

        //making frequency array

        int []arr=new int [26];

        int []arr2=new int [26];

        for(int i=0;i<magazine.length();i++){
             arr2[magazine.charAt(i)-'a']++;
        }

        for(int i=0;i<ransomNote.length();i++){

            arr[ransomNote.charAt(i)-'a']++;

        }

        int problem=0;

        for(int i=0;i<26;i++){

            if(arr[i]!=0){

                if(arr[i]>arr2[i]){
                    problem++;
                }

            }
        }

        if(problem!=0){
            return false;
        }
        else {
            return true;
        }

    }
}