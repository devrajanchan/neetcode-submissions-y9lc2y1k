class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean [] dp= new boolean[s.length()+1];
        dp[s.length()]=true;
        for(int i=s.length()-1;i>-1;i--)
        {
            for(String a:wordDict)
            {
                if(i+a.length()<=s.length()&&s.substring(i,i+a.length()).equals(a))
                {
                    dp[i]=dp[i+a.length()];
                }
                if(dp[i]) break;
            }
        }
        return dp[0];
    }
}
