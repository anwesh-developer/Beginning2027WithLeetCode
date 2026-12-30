class Solution {
    public String kthDistinct(String[] arr, int k) {
      HashMap<String , Integer> map = new HashMap<>();
      for(String x : arr){
        map.merge(x,1,Integer::sum);
      }  
      for(String x : arr){
        if(map.get(x) == 1) k--;
        if(k == 0) return x;
      }
      return "";
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna