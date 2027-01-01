/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        if(n==1) return n;
        int lw=1,hg=n;
        while(lw<hg){
            int md=lw+(hg-lw)/2;
            if(isBadVersion(md)){
                hg=md;
            }else{
                lw=md+1;
            }
        }
        return lw;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna