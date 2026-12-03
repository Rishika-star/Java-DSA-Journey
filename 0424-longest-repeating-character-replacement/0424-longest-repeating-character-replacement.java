class Solution {
    public int characterReplacement(String s, int k) {
         int[] freq = new int[26];

        int low = 0;
        int maxFreq = 0;
        int result = 0;

        for (int high = 0; high < s.length(); high++) {

            char ch = s.charAt(high);

            // Add current character
            freq[ch - 'A']++;

            // Track maximum frequency in current window
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // More than k replacements required
            while ((high - low + 1) - maxFreq > k) {

                char leftChar = s.charAt(low);

                freq[leftChar - 'A']--;

                low++;
            }

            // Update maximum valid window length
            result = Math.max(result, high - low + 1);
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna