class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
     int n = nums.length;
     if(k==0) return 0;
     int l=0,r=0;
     int pp=1;
     int ct = 0;
     while(r<n){
       pp*=nums[r];
       while(pp>=k && l<=r){
        pp/=nums[l];
        l++;
       }
     ct+=r-l+1;
     r++;
     }
     return ct;   
    }
}