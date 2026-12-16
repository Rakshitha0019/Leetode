class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> l=new ArrayList<>();
        
        HashSet<Integer> s=new HashSet<>();
        for(int x:nums)
        {
            s.add(x);
        }
        for(int i=1;i<=nums.length;i++)
        {
            if(!s.contains(i))
            {
                l.add(i);
            }
        }
        return l;
        
        
    }
}