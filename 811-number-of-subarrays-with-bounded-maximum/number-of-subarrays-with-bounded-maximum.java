class Solution {
     public int numSubarrayBoundedMax(int[] nums, int left, int right) {
       int n = nums.length;
       int ct = 0;
       int maxVal = 0;
       int l=0,r=0;
       int lastValidIndex = -1;
       while(r<n){
          maxVal = Math.max(maxVal,nums[r]);
          if(maxVal>right){
            l=r+1;
            r=r+1;
            maxVal = 0;
            lastValidIndex=-1;
            continue;
          }
          //ensure that the number is valid even for left bound,
          // else we duplicate taking count, while doing ct+=r-l+1
          // so we store the last valid index at which r is and then use that for counting the number of subarrays
          // [2,1,4,3]
        /*ex: l,r at l=0, r=1, ideally total subarray count is (r-l+1 = 1-0+1=2) ie --> [2,1] and [1], including the previous subarray{r-l+1 r=0,l=0 gives 1} ie [2]; we have a total of 3 subarrays, but notice that [1] in itself is an invalid  subarray, so we can't include this, and thus resort to finding the lastValidIndex*/
          if(nums[r]>=left) lastValidIndex = r;
          if(maxVal>=left) ct+=lastValidIndex-l+1;
          r++;
       }
       return ct;
     }
}