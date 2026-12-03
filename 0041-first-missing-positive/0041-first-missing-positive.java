class Solution {
    public int firstMissingPositive(int[] nums) {
       HashSet<Integer> set=new HashSet<>();
       Arrays.sort(nums);
       for(int num:nums){
        set.add(num);
       }
       for(int i=1;i<nums.length+1;i++){
        if(!set.contains(i)){
            return i;
        }
       }
       return nums[nums.length-1]+1;
        
    }
}