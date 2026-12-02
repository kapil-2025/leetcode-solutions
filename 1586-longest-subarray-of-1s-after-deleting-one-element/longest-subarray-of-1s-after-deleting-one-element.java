class Solution {
    public int longestSubarray(int[] nums) {
    
        int right=0; int left=0; int max=0; int n=nums.length;  int zeros=0;
        for(int i=right; i<n; i++){
            if(nums[i]==0){
                zeros++;
            }
            while(zeros>1){
                if(nums[left]==0){
                    zeros--;
                }
                left++;
            }
            max=Math.max(i-left,max);
        }
        return max; 
    }
}
 