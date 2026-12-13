class Solution {
    public String replaceDigits(String s) {
     char st[]=s.toCharArray();
     int l=s.length();
     for(int i=1;i<l;i+=2)
     {
        if(st[i]>=0)
        {
            st[i]=(char)(st[i-1]+(st[i]-'0'));
        }
     }  
     return new String(st);
     
        
    }
}