class Solution {
    private int helper(int m, int n, int i, int j,int[][] visited, int[][] mem) {
        if (i>=m || j>=n) return 0;
        if (visited[i][j]==1) return 0;
        if (i==m-1 && j==n-1) return 1;
        if (mem[i][j]!=-1) return mem[i][j];
        visited[i][j]=1;
        int a = helper(m,n,i+1,j,visited,mem);
        int b = helper(m,n,i,j+1,visited,mem);
        visited[i][j]=0;
        return mem[i][j]=a+b;
    }
    public int uniquePaths(int m, int n) {
        int[][] visited = new int[m][n];
        int[][] mem = new int[m][n];
        for(int i=0;i<m;i++) {
            Arrays.fill(visited[i],0);
            Arrays.fill(mem[i],-1);
        }
        return helper(m,n,0,0,visited,mem);
    }
}