class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer,List<int[]>> e= new HashMap<>();
        for(int[] t:times)
        {
            e.computeIfAbsent(t[0],key->new ArrayList<>()).add(new int[]{t[1],t[2]});
        }
        Set<Integer> v= new HashSet<>();
        int res=0;
        PriorityQueue<int[]> mHeap= new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        mHeap.offer(new int[]{0, k});
        while(!mHeap.isEmpty())
        {
            int [] curr=mHeap.poll();
            int w1=curr[0];int e1=curr[1];
            if(v.contains(e1)) continue;
            v.add(e1);
            res=w1;
            if(e.containsKey(e1))
            {
                for(int[] next:e.get(e1))
                {
                    if (!v.contains(next[0])) {
                        mHeap.offer(new int[]{w1 + next[1], next[0]});
                    }
                }
            }
        }
        return v.size() == n ? res : -1;
    }
}
