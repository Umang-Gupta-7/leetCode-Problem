class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> q=new LinkedList<>();
        int n=rooms.size();
        boolean[] visited=new boolean[n];
        q.add(0);
        visited[0]=true;
        while(!q.isEmpty()){
            int front=q.remove();
            for(int i=0;i<rooms.get(front).size();i++){
                int val=rooms.get(front).get(i);
                if(!visited[val]){
                    q.add(val);
                    visited[val]=true;
                }
            }
        }
        for(int i=0;i<n;i++)    if(!visited[i]) return false;
        return true;
    }
}