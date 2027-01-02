class Solution {
    public int longestValidSubarray(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        int ans=0;
        for(int i=0; i<n; i++){
            HashSet<Integer> set = new HashSet<>();
            long sum=0;
            for(int j=i; j<n; j++){
                sum+=nums[j];
                set.add(nums[j]);
                int len=j-i+1;
                if((sum % len)==0){
                    long avg = sum/len;
                    if(!set.contains((int)avg))
                        ans = Math.max(ans,len);
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna