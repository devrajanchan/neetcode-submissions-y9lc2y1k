class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int h : hand) {
            map.merge(h, 1, Integer::sum);
        }
        while(!map.isEmpty())
        {
            int small=map.firstKey();
            for(int i=small;i<small+groupSize;i++)
            {
                if(map.containsKey(i))
                {
                    map.computeIfPresent(i, (key, count) -> count > 1 ? count - 1 : null);                  
                }
                else return false;
            }
        }
        return true;
    }
}
