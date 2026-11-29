class Solution {
    public int longestOnes(int[] nums, int k) {
        int right=0; int left=0; int max=0; int n=nums.length;  int zeros=0;
        for(int i=right; i<n; i++){
            if(nums[i]==0){
                zeros++;
            }
            while(zeros>k){
                if(nums[left]==0){
                    zeros--;
                }
                left++;
            }
            max=Math.max(i-left+1,max);
        }
        return max; 
    }
}