class Solution {
    public int[] singleNumber(int[] nums) {
        int x = 0;
        if(nums.length  == 2) return nums;
        for(int a:nums){
            x ^=a;
        }
        x = x & -x;
        int a=0,b=0;
        for(int z:nums){
            if((x & z) == 0)
                a^=z;
            else
                b^=z;
        }
        return new int[]{a,b};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna