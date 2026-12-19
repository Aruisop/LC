class Solution {
     public boolean isPrefixString(String s, String[] words) {
         StringBuilder sb = new StringBuilder();
         int ind = 0;
         int n = words.length;
         for(String w:words){
             if(!s.startsWith(w) && ind==0) break;
             sb.append(w);
             if(sb.length()>s.length()) return false;
             //ind==0
             int w_len = sb.length();
             if(sb.toString().equals(s.substring(0,w_len))){
                 if(w_len==s.length()) return true;
             }
             ind++;
         }
         return false;
     }
}