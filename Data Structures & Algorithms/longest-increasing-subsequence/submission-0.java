class Solution {
    public int lengthOfLIS(int[] nums) {
        int [] LIS = new int[nums.length+1];
        Arrays.fill(LIS,1);
        for(int i=nums.length-2;i>=0;i--)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[j]>nums[i])
                {
                    LIS[i]=Math.max(LIS[i],1+LIS[j]);
                }
            }
        }
        return Arrays.stream(LIS).max().getAsInt();
    }
}
