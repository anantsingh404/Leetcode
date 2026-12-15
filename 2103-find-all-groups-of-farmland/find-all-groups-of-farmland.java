class Solution {
    private int br;
    private int cr;
    private void dfs(int [][]land,int i,int j,int n,int m)
    {
        if(i>=n || j>=m || land[i][j]==0)
        {
            return;
        }
        br=Math.max(i,br);
        cr=Math.max(j,cr);
        land[i][j]=0;
        dfs(land,i+1,j,n,m);
        dfs(land,i,j+1,n,m);
    }
    public int[][] findFarmland(int[][] land) {
         int n=land.length;
         int m=land[0].length;
         List<int[]>ans=new ArrayList<>();
         for(int i=0;i<n;i++)
         {
            for(int j=0;j<m;j++)
            {
                if(land[i][j]==1)
                {
                    br=i;
                    cr=j;
                    dfs(land,i,j,n,m);
                    ans.add(new int[]{i,j,br,cr});
                }
            }
         }
         return ans.toArray(new int[ans.size()][]);


    }
}