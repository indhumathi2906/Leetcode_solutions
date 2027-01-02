class Solution {
    public int majorityElement(int[] nums) {
        int maj_el=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(count==0){
                maj_el=nums[i];
            }
            if(maj_el==nums[i]){
                count++;
            }
            else{
                count--;
            }
        }
        return maj_el;
        
    }
}