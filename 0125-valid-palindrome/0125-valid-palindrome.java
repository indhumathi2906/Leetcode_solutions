class Solution {
    public boolean isPalindrome(String s) {
        s=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        int left=0;
        int right=s.length()-1;
        boolean flag=true;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                flag=false;
                break;
            }
            left++;
            right--;
        }
        if(flag){
            return true;
        }
        else{
           return false;
        }
        
    }
}