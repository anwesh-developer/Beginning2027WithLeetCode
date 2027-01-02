class Solution {
    public int scoresSum(int[] nums) {
        int n = nums.length;
        int ans=0;
        for(int i=0; i<n; i++){
            int arr[] = new int[10];
            int x = nums[i];
            while(x>0){
                int rem = x%10;
                arr[rem]+=rem;;
                x=x/10;
            }
            for(int j=0; j<10;j++){
                if(arr[j]>j)
                    ans+=arr[j];
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna