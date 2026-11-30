class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        HashSet<List<Integer>> ans=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            HashSet<Integer> seen=new HashSet<>();
            for(int j=i+1;j<nums.length;j++){
                int x=-(nums[i]+nums[j]);
                if(seen.contains(x)){
                   List<Integer> temp=new ArrayList<>(Arrays.asList(nums[i],nums[j],x));
                   Collections.sort(temp);
                   ans.add(temp);
                }
                seen.add(nums[j]);
            }
        }
        return new ArrayList<>(ans);
    }
}