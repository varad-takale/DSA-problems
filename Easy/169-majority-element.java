// 169. Majority Element (Easy)
// https://leetcode.com/problems/majority-element/
// Runtime: 8 ms  Memory: 62.9 MB
class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
           
        Arrays.sort(nums);
        return nums[n/2];

        }
    }

