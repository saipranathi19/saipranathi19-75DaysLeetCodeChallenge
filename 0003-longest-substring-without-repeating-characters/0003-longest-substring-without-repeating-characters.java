class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> s1 = new HashSet<>();
        int l=0,max=0;
        for(int i=0;i<s.length();i++)
        {
            while(s1.contains(s.charAt(i)))
            {
                s1.remove(s.charAt(l));
                l++;
            }
            s1.add(s.charAt(i));
            max = Math.max(max,i-l+1);
        }
        return max;
    }
}