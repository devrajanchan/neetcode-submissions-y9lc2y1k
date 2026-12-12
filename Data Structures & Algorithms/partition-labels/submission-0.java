class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character,Integer> map = new HashMap<>();
        char[] st=s.toCharArray();
        for(int i=0;i<s.length();i++)
        {
            map.merge(st[i], i, Math::max);
        }
        List<Integer> res = new ArrayList<>();
        int size=0;
        int max=Integer.MIN_VALUE;
        
        for(int i=0;i<s.length();i++)
        {
             size++;
            max=Math.max(max,map.get(st[i]));
            if(i==max)
            {
                res.add(size);
                size=0;
            }
        }
        return res;
    }
}
