class Solution {
    public int secondHighest(String s) {
        int first = Integer.MIN_VALUE;
        int second =Integer.MIN_VALUE;
        for(int i=0; i<s.length(); i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int x = c-'0';
                if(x>first){
                    second =first;
                    first = x;
                }else if(x == first){}
                else if(x>second){
                    second =x;
                }
            }
        }
        if((first == second )||(second == Integer.MIN_VALUE)) return -1;
        return second;        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna