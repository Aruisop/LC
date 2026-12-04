/*
problem statement: Given an array of strings arr[], implement an algorithm in the encode() function that can convert the given strings into a single encoded string, which can be transmitted over the network and then decoded back into the original array of strings from the encoded string. The decoding will happen in the decode() function.

The encoding rule used here is:

Each string is stored as length + "/:" + actual string.
During decoding, we first read the length before the delimiter "/:", and then extract that many characters as the original string.
This approach works for all ASCII characters since the length ensures correct parsing regardless of string content.

Note: You are not allowed to use any inbuilt serialize method.  

Constraints:

1 ≤ |arr|, |arr[i]| ≤ 100
arr[i] contains any possible characters out of the 256 ASCII characters.


*/ 
class Solution {

    public String encode(String arr[]) {
        // write your logic to encode the strings
        StringBuilder sb = new StringBuilder();
        for(String w:arr){
            int len = w.length();
            sb.append(len+"/:");
            sb.append(w);
        }
        return sb.toString();
    }

    public ArrayList<String> decode(String s) {
        // write your logic to decode the string
        ArrayList<String> ans = new ArrayList<>();
        int n = s.length();
        int l=0;
        while(l<n){
             int len=0;
             while(l<n && Character.isDigit(s.charAt(l))){
                //make this a num via -'0'
               len = len*10+s.charAt(l)-'0';
               l++;
             } 
             if(len+l+2<=n) ans.add(s.substring(l+2,len+l+2));
             l=len+l+2;
        }
        return ans;
    }
}
