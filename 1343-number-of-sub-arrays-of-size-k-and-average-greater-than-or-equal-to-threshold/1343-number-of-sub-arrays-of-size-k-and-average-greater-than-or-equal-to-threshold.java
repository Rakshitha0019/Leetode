class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum=0;
        double avg=0;
        int c=0;
        int n=arr.length;
        for(int i=0;i<k;i++)
        {
            sum+=arr[i];
            
        }
        avg=(double)sum/k;
        if(avg>=threshold)
         {
                c++;
         }
        for(int i=k;i<n;i++)
        {
            sum=sum+arr[i]-arr[i-k];
            avg=(double)sum/k;
            if(avg>=threshold)
            {
                c++;
            }
        }
        
        return c;
    }
}