class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;

        // 1. Find the maximum pile size
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        int ans = high;

        // 2. Binary search for the minimum valid eating speed
        while (low <= high) {
            int mid = low + (high - low) / 2; // 'mid' is the eating speed (k)
            long totalHours = 0;              // Use 'long' to prevent integer overflow

            for (int pile : piles) {
                // Cast to double so Math.ceil works properly (or use: (pile + mid - 1) / mid)
                totalHours += Math.ceil((double) pile / mid);
            }

            if (totalHours <= h) {
                ans = mid;        // Valid speed found; try to find an even slower speed
                high = mid - 1;
            } else {
                low = mid + 1;    // Too slow (took > h hours); must eat faster
            }
        }

        return ans;
    }
}