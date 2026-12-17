class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int pre[] = new int[n];
        int suf[] = new int[n];

        if(n <= 2) return n;

        pre[0] = 1;
        suf[n - 1] = 1;
        pre[1] = 2;
        suf[n - 2] = 2;

        int maxlen = 1;

        for(int i = 2; i < n; i++) {
            int d1 = nums[i] - nums[i - 1];
            int d2 = nums[i - 1] - nums[i - 2];

            if(d1 == d2) {
                pre[i] = pre[i - 1] + 1;
            } else {
                pre[i] = 2;
            }
        }

        for(int i = n - 3; i >= 0; i--) {
            int d1 = nums[i] - nums[i + 1];
            int d2 = nums[i + 1] - nums[i + 2];

            if(d1 == d2) {
                suf[i] = suf[i + 1] + 1;
            } else {
                suf[i] = 2;
            }
        }

        for(int i = 0; i < n; i++) {
            maxlen = Math.max(maxlen, pre[i]);
            maxlen = Math.max(maxlen, suf[i]);
        }

        for(int i = 0; i < n; i++) {

            if(i == 0) {
                maxlen = Math.max(maxlen, suf[1] + 1);
                continue;
            }

            if(i == n - 1) {
                maxlen = Math.max(maxlen, pre[n - 2] + 1);
                continue;
            }

            maxlen = Math.max(maxlen, pre[i - 1] + 1);
            maxlen = Math.max(maxlen, suf[i + 1] + 1);

            long diff = (long) nums[i + 1] - nums[i - 1];

            if(diff % 2 == 0) {
                long d = diff / 2;

                int left = 1;
                int right = 1;

                if(i > 1 &&
                   (long) nums[i - 1] - nums[i - 2] == d) {
                    left = pre[i - 1];
                }

                if(i + 2 < n &&
                   (long) nums[i + 2] - nums[i + 1] == d) {
                    right = suf[i + 1];
                }

                maxlen = Math.max(maxlen, left + 1 + right);
            }
        }

        return Math.min(maxlen, n);
    }
}//potd