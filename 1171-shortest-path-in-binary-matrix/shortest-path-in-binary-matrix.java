class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        if(grid[0][0]==1||grid[m-1][n-1]==1){
            return -1;
        }
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{0,0,1});
        grid[0][0]=1;
         int[] x={-1,-1,-1,0,0,1,1,1};
        int[] y={-1,0,1,-1,1,-1,0,1};
        while(!q.isEmpty()){
           int[] curr=q.poll();
           int r=curr[0];
           int c=curr[1];
           int dist=curr[2];
           if(r==m-1&&c==n-1){
            return dist;
           }
           for(int k=0;k<8;k++){
            int nr=r+x[k];
            int nc=c+y[k];
            if(nr>=0&&nr<m&&nc>=0&&nc<n&&grid[nr][nc]==0){
                q.offer(new int[] {nr,nc,dist+1});
                grid[nr][nc]=1;
            }
           }
        }
        return -1;
    }
}