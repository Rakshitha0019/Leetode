class Solution {
    public long maxProduct(int[] nums) {
        long max1=Integer.MIN_VALUE;
        long max2=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            long temp=Math.abs(nums[i]);
            if(temp>=max1)
            {
                max2=max1;
                max1=temp;
            }
            else if(temp>max2)
            {
                max2=temp;
            }
        }
        return max1*max2*100000L;
        
    }
}