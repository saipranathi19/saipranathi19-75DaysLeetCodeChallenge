class Solution {
    public int fib(int n) {
        if(n<=1) return n;
        int a =0;
        int b =1;
        int s=0;
        for(int i=0;i<n-1;i++)
        {
            s = a+b;
            a = b;
            b = s;
        }
        return s;
    }
}