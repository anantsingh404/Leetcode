class Solution {
    public int longestSubarray(int[] nums) {
      int ans=1;
      int n=nums.length;

      int []prefix=new int[n];
      int []suffix=new int[n];
      prefix[0]=1;
      suffix[n-1]=1;
      for(int i=1;i<n;i++)
      {
        if(nums[i]>=nums[i-1])
        {
            
            prefix[i]=prefix[i-1]+1;
            
        }
        else{
            prefix[i]=1;
        }
        ans=Math.max(ans,prefix[i]);
      } 
      for(int i=n-2;i>=0;i--)
      {
        if(nums[i]<=nums[i+1])
        {
            
            suffix[i]=suffix[i+1]+1;
        }
        else{
            
            suffix[i]=1;
        }
        ans=Math.max(ans,suffix[i]);
      } 
     if (n > 1) {
            ans = Math.max(ans, suffix[1] + 1);
            ans = Math.max(ans, prefix[n - 2] + 1);
        }
     for (int i = 1; i < n - 1; i++) {
            // Extend left run into nums[i]
            ans = Math.max(ans, prefix[i - 1] + 1);
            // Extend right run backward into nums[i]
            ans = Math.max(ans, suffix[i + 1] + 1);
            // Bridge left and right runs by setting nums[i] in [nums[i-1], nums[i+1]]
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, prefix[i - 1] + 1 + suffix[i + 1]);
            }
        }
        return ans;
    }
}