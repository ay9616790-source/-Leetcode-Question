
import java.util.*;

class Solution {

    HashMap<Long, Long> map = new HashMap<>();
    long[] dp;

    public long maximumTotalDamage(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            long x = nums[i];
            map.put(x, map.getOrDefault(x, 0L) + 1);
        }

        long[] arr = new long[map.size()];

        int k = 0;

        for (Long key : map.keySet()) {
            arr[k] = key;
            k++;
        }

        Arrays.sort(arr);

        dp = new long[arr.length];
        Arrays.fill(dp, -1);

        return solve(0, arr);
    }

    long solve(int i, long[] arr) {

        if (i >= arr.length) return 0;

        if (dp[i] != -1) return dp[i];

        long skip = solve(i + 1, arr);

        int j = findIdx(i + 1, arr, arr[i] + 2);

        long damage = arr[i] * map.get(arr[i]);

        long take = damage + solve(j, arr);

        return dp[i] = Math.max(take, skip);
    }

    int findIdx(int i, long[] arr, long target) {

        int low = i;
        int high = arr.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
