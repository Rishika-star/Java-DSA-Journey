import java.util.HashMap;

class Solution {
    public int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        int low = 0;
        int result = 0;

        for (int high = 0; high < fruits.length; high++) {

            int fruit = fruits[high];

            // Add current fruit to the window
            freq.put(fruit, freq.getOrDefault(fruit, 0) + 1);

            // More than 2 fruit types -> shrink window
            while (freq.size() > 2) {

                int leftFruit = fruits[low];

                freq.put(leftFruit, freq.get(leftFruit) - 1);

                if (freq.get(leftFruit) == 0) {
                    freq.remove(leftFruit);
                }

                low++;
            }

            // Update maximum number of fruits collected
            result = Math.max(result, high - low + 1);
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna