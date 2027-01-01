/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
      int mini=1;
      int maxi=n;
      int bad=-1;
      while(mini<=maxi)
      {
        int mid=mini+(maxi-mini)/2;
        if(isBadVersion(mid))
        {   bad=mid;
            maxi=mid-1;
        }
        else
        {
            mini=mid+1;
        }
      }
      return bad;    
    }
}