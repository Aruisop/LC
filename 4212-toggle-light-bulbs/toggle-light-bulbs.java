class Solution {
     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
         List<Integer>ans = new ArrayList<>();
         //start indexing from 1 over here
         //1..100
         boolean bool_bulbs[]=new boolean[101];
         for(int bulb:bulbs){
             //toggle to true if false
             if(bool_bulbs[bulb]==false) bool_bulbs[bulb] = true;
             else if(bool_bulbs[bulb]) bool_bulbs[bulb] = false;
         }
         for(int i=0;i<101;i++){
            if(bool_bulbs[i]) ans.add(i);
         }
         return ans;
     }
}