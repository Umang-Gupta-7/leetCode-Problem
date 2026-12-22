class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            List<Integer> list=new ArrayList<>();
            adj.add(list);
        }
        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];int b=edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        Queue<Integer> q=new LinkedList<>();
        q.add(source);
        boolean[] visited=new boolean[n];
        visited[source] =true;
        while(!q.isEmpty()){
            int front=q.remove();
            for(int ele:adj.get(front)){
                if(!visited[ele]){
                    q.add(ele);
                    visited[ele]=true;
                }
            }
        }
        return visited[destination];
    }
}