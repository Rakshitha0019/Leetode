class Solution {
    public int mostFrequentEven(int[] nums) {
        int n=nums.length;
        int max=0;
        int ans=-1;
        for(int i=0;i<n;i++)
        {
            
          if(nums[i]%2==0)
          {
              int c=0;
              for(int j=0;j<n;j++)
               {
              
                    if(nums[i]==nums[j])
                    {
                        c++;
                        
                    }
                }
                if(c>max || (c==max && nums[i]<ans))
                {
                    max=c;
                    ans=nums[i];
                }

            }
        }
       
         return ans;
    }
}