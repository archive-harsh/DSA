class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length, n=grid[0].length;
        int time=2;
        boolean changed=true;

        while(changed){
            changed=false;

            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(grid[i][j]!=time) continue;

                    if(rot(grid,i+1,j,time)) changed=true;
                    if(rot(grid,i-1,j,time)) changed=true;
                    if(rot(grid,i,j+1,time)) changed=true;
                    if(rot(grid,i,j-1,time)) changed=true;
                }
            }
            if(changed) time++;
        }

        for(int[] row:grid)
            for(int x:row)
                if(x==1) return -1;

        return time-2;
    }

    boolean rot(int[][] g,int i,int j,int t){
        if(i<0 || j<0 || i>=g.length || j>=g[0].length || g[i][j]!=1)
            return false;

        g[i][j]=t+1;
        return true;
    }
}