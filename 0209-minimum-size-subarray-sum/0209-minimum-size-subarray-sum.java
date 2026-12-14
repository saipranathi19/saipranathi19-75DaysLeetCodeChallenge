class Solution {
    public int minSubArrayLen(int target, int[] nums) {
      int left = 0;
      int sum = 0;
      int minlen = Integer.MAX_VALUE;
      for(int i = left;i<nums.length;i++)
      {
        sum+=nums[i];
        while(sum>=target)
        {
            minlen = Math.min(minlen,i-left+1);
            sum = sum-nums[left];
            left++;
        }


      }
      return (minlen==Integer.MAX_VALUE?0:minlen);
    }
}