class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        PriorityQueue<int[]> mHeap= new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        Map<Integer,Integer> res = new HashMap<>();
        int i=0;
        for(int q:Arrays.stream(queries).sorted().toArray())
        {
            
            while(i<intervals.length && intervals[i][0]<=q)
            {
                int l=(intervals[i][1]-intervals[i][0]+1);
                int r=intervals[i][1];
                mHeap.offer(new int[]{l,r});
                i++;
            }
            
            while(!mHeap.isEmpty() && mHeap.peek()[1]<q)
            {
                mHeap.poll();
            }
            res.put(q, mHeap.isEmpty()?-1:mHeap.peek()[0]);
        }
        int [] result=new int[queries.length];
        for(int j=0;j<queries.length;j++)
        {
            result[j]=res.get(queries[j]);
        }
        return result;
    }
}
