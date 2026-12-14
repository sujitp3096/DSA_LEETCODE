class Solution {
    public int equalSubstring(String s, String t, int maxCost) {

        int left = 0;
        int sum = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {

            // Calculate cost of changing current character
            int cost = Math.abs(s.charAt(right) - t.charAt(right));

            // Expand window
            sum += cost;

            // Shrink window if budget is exceeded
            while (sum > maxCost) {
                sum -= Math.abs(s.charAt(left) - t.charAt(left));
                left++;
            }

            // Update maximum valid window length
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}