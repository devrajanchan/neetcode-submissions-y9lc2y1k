class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if(n<=1) return intervals;
        List<int[]> merged= new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        for(int [] curr:intervals)
        {
            if(merged.isEmpty() || merged.getLast()[1]<curr[0])
            {
                merged.add(curr);
            }
            else{
                merged.getLast()[0]=Math.min(curr[0],merged.getLast()[0]);
                merged.getLast()[1]=Math.max(curr[1],merged.getLast()[1]);
            }
        }
        return merged.toArray(new int [merged.size()][]);
    }
}
