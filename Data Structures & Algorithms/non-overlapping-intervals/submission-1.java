class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> res = new ArrayList<>();
        int prevEnd=intervals[0][1];
        res.add(intervals[0]);
        for(int i=1;i<intervals.length;i++)
        {
            if(intervals[i][0]>=prevEnd)
            {
                prevEnd=intervals[i][1];
                res.add(intervals[i]);
            }
            else{
                prevEnd=Math.min(intervals[i][1],prevEnd);
                if(prevEnd==intervals[i][1])
                {
                    res.removeLast();
                    res.add(intervals[i]);
                } 
            }   
            
        }
        return intervals.length-res.size();
    }
}
