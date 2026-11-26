class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
        int sum=0;
        int count=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum==k) count++;
            count+=h.getOrDefault(sum-k,0);
            h.put(sum,h.getOrDefault(sum,0)+1);
        }
        return count;
    }
}