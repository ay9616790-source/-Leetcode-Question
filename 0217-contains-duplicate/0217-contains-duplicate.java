import java.util.*;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);  // Sort array first
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) return true; // check consecutive elements
        }
        return false;
    }
}
