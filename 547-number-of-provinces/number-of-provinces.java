class Solution {
    public void bfs(Queue<Integer> q,int[][] arr,boolean[] visited,int i){
        visited[i]=true;
        q.add(i);
        while(!q.isEmpty()){
            int front=q.remove();
             for(int j=0;j<arr[front].length;j++){
                if(arr[front][j]==1 && !visited[j]){
                    q.add(j);
                    visited[j]=true;
                }
            }
        }      
    }
    public int findCircleNum(int[][] arr) {
        int n=arr.length,count=0;
        boolean[] visited=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(!visited[i]){
                bfs(q,arr,visited,i);
                count++;
            }
        }
        return count;
    }
}