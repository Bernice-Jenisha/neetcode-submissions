class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue pq=new PriorityQueue<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer>[] buckets=new List[nums.length+1];
        for(int key:map.keySet())
        {
            int b=map.get(key);
            if(buckets[b]==null) buckets[b]=new ArrayList<>();
            buckets[b].add(key);
        }
        int[] result=new int[k];
        int index=0;
        for(int i=buckets.length-1;i>=0 && index<k;i--)
        {
            if(buckets[i]!=null){
            for(int v:buckets[i])
            {
                result[index++]=v;
                if(index==k)break;
            }
            }
        }
        return result;
    }
}
