class Solution {
     public long appealSum(String s) {
        //TC: O(n) optimal
        //SC: O(n) 
       int n = s.length();
       long ans  = 0;
       HashMap<Character,Integer>lastSeen = new HashMap<>();
       for(int i=0;i<n;i++){
          int lastSeenIndex = lastSeen.getOrDefault(s.charAt(i),-1);
          ans += (long)(i-lastSeenIndex)*(n-i);
          lastSeen.put(s.charAt(i),i);
       }
       return ans;   
     }
}