class Solution {
    class pair{
        int r;
        int c;
        pair(int row,int col){
            r=row;
            c=col;
        }
    }
    public boolean valid(int r,int c,int m,int n){
        if(r<m&&r>=0&&c<n&&c>=0){
            return true;
        }else{
            return false;
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;
        if(image[sr][sc]==color){
            return image;
        }
        Queue<pair> q=new LinkedList<>();
        q.offer(new pair(sr,sc));
        int org=image[sr][sc];
        image[sr][sc]=color;
        while(!q.isEmpty()){
            pair curr=q.poll();
            int or=curr.r;
            int oc=curr.c;
            int[] x={-1,1,0,0};
            int[] y={0,0,-1,1};
            for(int k=0;k<4;k++){
                int nr=x[k]+or;
                int nc=y[k]+oc;
                if(valid(nr,nc,m,n)&&image[nr][nc]==org){
                    q.offer(new pair(nr,nc));
                    image[nr][nc]=color;
                }
            }
            
        }
        return image;
    }
}