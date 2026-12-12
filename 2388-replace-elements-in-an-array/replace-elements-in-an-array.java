class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
       HashMap<Integer,Integer>mp=new HashMap<>();
       int n=nums.length;
       int m=op.length;
       for(int i=0;i<n;i++)
       {
        mp.put(nums[i],i);
       }
       for(int [] itr:op)
       {
        int x=itr[0];
        int y=itr[1];
        int idx=mp.get(x);
        nums[idx]=y;
        mp.remove(x);
        mp.put(y,idx);

       }
      return nums;
    }
}