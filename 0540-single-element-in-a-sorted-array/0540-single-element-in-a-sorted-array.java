class Solution {
    public int singleNonDuplicate(int[] a) {
        int i=0;
        int j=a.length-1;
        while(i<j)
        {
            int m=(i+j)/2;
            if(m%2 ==1)
            {
                m--;
            }
            if(a[m]==a[m+1])
            {
                i=m+2;
            }
            else
            {
              j=m;
            }
        }
        return a[i];
        
    }
}