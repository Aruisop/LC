class Solution {
     private static int[] getNSL(int nums[], int n){
      int res[]=new int[n];
      Stack<Integer>st=new Stack<>();
      for(int i=0;i<n;i++){
        while(!st.isEmpty() && nums[st.peek()]>nums[i]) st.pop();
        res[i]=st.isEmpty()?-1:st.peek();
        st.push(i);
      }
      return res;
     }
     
     private static int[] getNSR(int nums[], int n){
      int res[]=new int[n];
      Stack<Integer>st=new Stack<>();
      for(int i=n-1;i>=0;i--){
        while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
        res[i]=st.isEmpty()?n:st.peek();
        st.push(i);
      }
      return res;
     }
     
     private static int[] getNGL(int nums[], int n){
      int res[]=new int[n];
      Stack<Integer>st=new Stack<>();
      for(int i=0;i<n;i++){
        while(!st.isEmpty() && nums[st.peek()]<nums[i]) st.pop();
        res[i]=st.isEmpty()?-1:st.peek();
        st.push(i);
      }
      return res;
     }

     private static int[] getNGR(int nums[], int n){
      int res[]=new int[n];
      Stack<Integer>st=new Stack<>();
      for(int i=n-1;i>=0;i--){
        while(!st.isEmpty() && nums[st.peek()]<=nums[i]) st.pop();
        res[i]=st.isEmpty()?n:st.peek();
        st.push(i);
      }
      return res;
     }

     private static long sumOfSubArrMins(int nums[]){
       int n = nums.length; 
       int nsl[]=getNSL(nums,n);
       int nsr[]=getNSR(nums,n);
       long sum = 0;
       long prod = 1;
       for(int i=0;i<n;i++){
           long left = i-nsl[i];
           long right = nsr[i]-i;
           prod = (long)left*right*nums[i];
           sum+=prod;
       }
       return sum;
     } 
     private static long sumOfSubArrMaxs(int nums[]){
       int n = nums.length; 
       int ngl[]=getNGL(nums,n);
       int ngr[]=getNGR(nums,n);
       long sum = 0;
       long prod = 1;
       for(int i=0;i<n;i++){
           long left = i-ngl[i];
           long right = ngr[i]-i;
           prod = (long)left*right*nums[i];
           sum+=prod;
       }
       return sum;
     }
     public long subArrayRanges(int[] nums) {
         //TC: O(n), monotonic stack, not derivable. 
         //SC: O(1)    
         return sumOfSubArrMaxs(nums)-sumOfSubArrMins(nums);
     }
}