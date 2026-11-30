// Needs revn :( {Unintuitive}
class Solution {
     public String findOrder(String[] words) {
         // code here
         List<List<Integer>>adj = new ArrayList<>();
         boolean vis[]=new boolean[26];
         boolean edgeVis[][]=new boolean[26][26];
         int indeg[]=new int[26];
         for(int i=0;i<26;i++){
             adj.add(new ArrayList<>());
         }
         //mark all letters in str as vis
         for(String word:words){
             for(char ch:word.toCharArray()){
                 vis[ch-'a']=true;
             }
         }
         int n = words.length;
         // check the curr and next word after
         for(int i=0;i<n-1;i++){
             String curr = words[i];
             String next = words[i+1];
             if(curr.length()>next.length() && curr.startsWith(next)){
                 return "";
             }
             int len = Math.min(curr.length(),next.length());
             for(int j=0;j<len;j++){
                 int f_c = curr.charAt(j);
                 int f_n = next.charAt(j);
                 // break out after first mismatch as the chain has been found
                 if(f_c!=f_n){
                     int u = f_c-'a';
                     int v = f_n-'a';
                     if(!edgeVis[u][v]){
                         adj.get(u).add(v);
                         indeg[v]++;
                         edgeVis[u][v]=true;
                     }
                     //break here gng
                     break;
                 }
             }
         }
         Queue<Integer>q=new LinkedList<>();
         //bfs init
         for(int i=0;i<26;i++){
             if(vis[i] && indeg[i]==0) q.offer(i);
         }
         StringBuilder sb = new StringBuilder();
         //bfs
         while(!q.isEmpty()){
             int curr = q.poll();
             sb.append((char)(curr+'a'));
             for(int neigh:adj.get(curr)){
                 indeg[neigh]--;
                 if(indeg[neigh]==0)q.offer(neigh);
             }
         }
         //stupid aah cycle detection
         int count_chars =0;
         for(boolean v:vis){
             if(v) count_chars++;
         }
         return (count_chars==sb.length())?sb.toString():"";
     }
}
