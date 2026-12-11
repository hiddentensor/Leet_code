class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        left[0] = -1;
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = -1;
                for (int k = i + 2; k <= n; k++) {
                    left[k] = -1;
                }
                break;
            }

            left[i + 1] = j;
            j++;
        }

        right[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
                for (int k = i - 1; k >= 0; k--) {
                    right[k] = -1;
                }
                break;
            }

            right[i] = j;
            j--;
        }

        for (int i = 0; i < n; i++) {
            if (left[i] != -1 || i == 0) {
                if (right[i + 1] != -1 || i == n - 1) {
                    int l = left[i];
                    int r = right[i + 1];

                    if (r - l >= 2) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}