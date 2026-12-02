class Solution {
    private void dfs(int node,String s,List<List<Integer>>ls,boolean[]vis,List<Integer>indices,List<Character>chars)
    {
    vis[node]=true;
    indices.add(node);
    chars.add(s.charAt(node));
    for(int neighbor:ls.get(node))
    {
        if(!vis[neighbor])
        {
            dfs(neighbor,s,ls,vis,indices,chars);
        }
    }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
      List<List<Integer>>ls=new ArrayList<>();
      int n=s.length();
      for(int i=0;i<n;i++)
      {
        ls.add(new ArrayList<>());
      } 
      for(int i=0;i<pairs.size();i++)
      {
        int x=pairs.get(i).get(0);
        int y=pairs.get(i).get(1);
        ls.get(x).add(y); 
        ls.get(y).add(x);
      }
      boolean []vis=new boolean[n];
      char []res=new char[n];
      for(int i=0;i<n;i++)
      {
        if(!vis[i])
        {
            List<Integer>indices=new ArrayList<>();
             List<Character>chars=new ArrayList<>();
             dfs(i,s,ls,vis,indices,chars);
             Collections.sort(indices);
             Collections.sort(chars);
             for(int j=0;j<indices.size();j++)
             {
                res[indices.get(j)]=chars.get(j);
             }
        }
      }
      return new String(res);


    }
}