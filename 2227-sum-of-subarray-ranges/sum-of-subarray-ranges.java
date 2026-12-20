class Solution {
     public long subArrayRanges(int[] nums) {
        //TC:O(n^2), brute force
        //SC: O(1) 
       int n = nums.length;
       long ans = 0;
       for(int i=0;i<n;i++){
         int max = Integer.MIN_VALUE;
         int min = Integer.MAX_VALUE;
         for(int j=i;j<n;j++){
              max=Math.max(max,nums[j]);
              min=Math.min(min,nums[j]);
              ans+=(max-min);
         }
       }
       return ans;   
     }
}