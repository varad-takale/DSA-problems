// 171. Excel Sheet Column Number (Easy)
// https://leetcode.com/problems/excel-sheet-column-number/
// Runtime: 1 ms  Memory: 42.9 MB
class Solution {
    public int titleToNumber(String columnTitle) {
        int n = columnTitle.length();

        int result = 0;

        for (int i = 0; i < n; i++) {

            int value = columnTitle.charAt(i) - 'A' + 1;
            result = result * 26 + value;
        }

        return result;
    }

}
