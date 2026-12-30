class Solution {
    public int missingNumber(int[] nums) {
       int n = nums.length;
       int x = (n*(n+1))/2;
       for(int z:nums){
        x-=z;
       }
       return x;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna