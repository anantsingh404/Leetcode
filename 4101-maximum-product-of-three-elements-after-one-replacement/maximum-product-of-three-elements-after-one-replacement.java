class Solution {
    public long maxProduct(int[] nums) {
    long ans=1;
    int n=nums.length;
    long firstlargest=Long.MIN_VALUE;
    long secondlargest=Long.MIN_VALUE;
    for(int i=0;i<n;i++)
    {
        if(nums[i]<0)
        {
            nums[i]=nums[i]*-1;
        }
        if(nums[i]>firstlargest)
        {
            secondlargest=firstlargest;
            firstlargest=nums[i];
        }
        else if(nums[i]>=firstlargest)
        {
            secondlargest=nums[i];
            
        }
          else if(nums[i]>=secondlargest)
        {
            secondlargest=nums[i];
            
        }
    }
   // Arrays.sort(nums);
    ans*=1e5;
    ans*=firstlargest;
    ans*=secondlargest;
    return ans;

    }
}