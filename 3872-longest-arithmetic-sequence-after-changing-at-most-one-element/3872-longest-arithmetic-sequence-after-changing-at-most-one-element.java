
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at i
        for (int i = 0; i < n; i++) {
            left[i] = 1;

            if (i > 0) {
                left[i] = 2;
            }

            if (i >= 2 &&
                nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;

            if (i + 1 < n) {
                right[i] = 2;
            }

            if (i + 2 < n &&
                nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 2;

        // No replacement
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        // Replace at most one element
        for (int i = 0; i < n; i++) {

            // Extend from left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Extend from right
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Join left and right sides
            if (i > 0 && i + 1 < n) {

                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {

                    int d = diff / 2;

                    int l = 1;
                    int r = 1;

                    if (i >= 2 &&
                        nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n &&
                        nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + r + 1);
                }
            }
        }

        return ans;
    }
}

