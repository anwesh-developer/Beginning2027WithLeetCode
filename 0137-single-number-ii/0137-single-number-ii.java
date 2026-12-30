class Solution {
    public int singleNumber(int[] nums) {
        int x=0;
        int y=0;
        for(int num : nums){
            x = (x ^ num) & ~y;
            y = (y ^ num) & ~x;
        }
        return x;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna