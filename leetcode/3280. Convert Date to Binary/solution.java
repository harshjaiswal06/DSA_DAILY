/*
Problem: 3280. Convert Date to Binary
Platform: LeetCode
Problem Link: https://leetcode.com/problems/convert-date-to-binary/

Approach:
Traverse the date string and extract each numeric component separated by '-'.
Convert each component into binary using repeated division by 2.
Reverse the binary digits and join the components using '-'.
Return the converted date.

Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public String convertDateToBinary(String date) {
        String con = "";
        String main = "";

        for (int i = 0; i < date.length(); i++) {
            if (date.charAt(i) == '-') {
                String ans = "";

                int g = Integer.parseInt(con);

                while (g > 0) {
                    ans += (g % 2) + "";
                    g = (int) g / 2;
                }

                con = "";

                for (int ip = ans.length() - 1; ip >= 0; ip--) {
                    main += ans.charAt(ip) + "";
                }

                main += "-";
            } else {
                con += date.charAt(i) + "";
            }
        }

        String ans = "";

        int g = Integer.parseInt(con);

        while (g > 0) {
            ans += (g % 2) + "";
            g = (int) g / 2;
        }

        con = "";

        for (int ip = ans.length() - 1; ip >= 0; ip--) {
            main += ans.charAt(ip) + "";
        }

        return main;
    }
}