class Pair{
    int row;int col;
    Pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public void bfs(char[][] grid,boolean[][] visited,Queue<Pair> q,int row,int col){
        int n=grid.length,m=grid[0].length;
        q.add(new Pair(row,col));
        visited[row][col]=true;
        while(!q.isEmpty()){
            Pair front=q.remove();
            row=front.row;col=front.col;
            if(row+1<n && !visited[row+1][col] && grid[row+1][col]=='1'){
                q.add(new Pair(row+1,col));
                visited[row+1][col]=true;
            }
            if(row-1>=0 && !visited[row-1][col] && grid[row-1][col]=='1'){
                q.add(new Pair(row-1,col));
                visited[row-1][col]=true;
            }
            if(col+1<m && !visited[row][col+1] && grid[row][col+1]=='1'){
                q.add(new Pair(row,col+1));
                visited[row][col+1]=true;
            }
            if(col-1>=0 && !visited[row][col-1] && grid[row][col-1]=='1'){
                q.add(new Pair(row,col-1));
                visited[row][col-1]=true;
            }
        }
        
    }
    public int numIslands(char[][] grid) {
        int n=grid.length,m=grid[0].length,count=0;
        boolean[][] visited=new boolean[n][m];
        Queue<Pair> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    bfs(grid,visited,q,i,j);
                    count++;
                }
            }
        }
        return count;
    }
}