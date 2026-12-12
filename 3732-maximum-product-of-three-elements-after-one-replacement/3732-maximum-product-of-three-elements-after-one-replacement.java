class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long a = (long) nums[n-1] * nums[n-2] * nums[n-3];
        long b = (long) nums[n-1] * nums[0] * nums[1];

        long[] abs = new long[n];

        for (int i = 0; i < n; i++) {
            abs[i] = Math.abs((long) nums[i]);
        }

        Arrays.sort(abs);

        long c = 100000L * abs[n-1] * abs[n-2];

        return Math.max(c, Math.max(a, b));
    }
}