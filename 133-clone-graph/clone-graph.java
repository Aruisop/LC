/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
     private static void dfs(HashMap<Node,Node>mp,Node curr){
       if(mp.containsKey(curr)) return;
       mp.put(curr,new Node(curr.val,new ArrayList<Node>()));
       for(Node neighs:curr.neighbors){
        dfs(mp,neighs);
        mp.get(curr).neighbors.add(mp.get(neighs));
       }
     }
     public Node cloneGraph(Node node) {
        //slightly diff approach from the prev ones
       HashMap<Node,Node>mp=new HashMap<>();
       if(node==null) return null;
       dfs(mp,node);
       return mp.get(node);
     }
}