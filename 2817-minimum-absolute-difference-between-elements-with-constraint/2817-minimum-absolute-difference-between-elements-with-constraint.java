class Solution {
    public int minAbsoluteDifference(List<Integer> nums, int x) {
        TreeSet<Integer> set=new TreeSet<>();
        int mini=Integer.MAX_VALUE;
        for(int i=x;i<nums.size();i++){
           set.add(nums.get(i-x));
           Integer up=set.ceiling(nums.get(i));
           if(up!=null){
            mini=Math.min(mini,Math.abs(nums.get(i)-up));
           }

           Integer low=set.floor(nums.get(i));
           if(low!=null){
            mini=Math.min(mini,Math.abs(nums.get(i)-low));
           }

        }
        return mini;
    }
}