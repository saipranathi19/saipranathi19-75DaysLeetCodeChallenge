class Solution {
    public int myAtoi(String s) {
        int i=0,sign=1;
        while(s.length()>i&&s.charAt(i)==' ')
        i++;

        if(s.length()>i&&s.charAt(i)=='-')
        {
            sign=-1;
            i++;
        }
        else
        if(s.length()>i&&s.charAt(i)=='+')
        {
            sign=1;
            i++;
        }
         long num=0;
         while(s.length()>i&&s.charAt(i)>='0'&&s.charAt(i)<='9')
         {
            int d = s.charAt(i)-'0';
            num = num*10+d;
            if(sign*num>Integer.MAX_VALUE)
            return Integer.MAX_VALUE;
            if(sign*num<Integer.MIN_VALUE)
            return Integer.MIN_VALUE;
            i++;

         }
         return (int)(num*sign);



    }
}