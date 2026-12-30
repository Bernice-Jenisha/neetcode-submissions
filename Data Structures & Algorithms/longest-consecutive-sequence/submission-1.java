class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0)return 0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        int length;
        int maxlength=Integer.MIN_VALUE;
        for(int num:set)
        {
            if(num==Integer.MIN_VALUE || !set.contains(num-1))
            {
                int current=num;
                length=1;
                while(set.contains(current+1))
                {
                    current++;
                    length++;
                }
                maxlength=Math.max(maxlength,length);
            }
        }
        return maxlength;
    }
}
