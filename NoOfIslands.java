public class NoOfIslands{
     public void dfs (char[][] grid, int i, int j, int rows, int cols){
        if(i<0 || j<0 || i>=rows || j>=cols|| grid[i][j]=='0')
            return;
        grid[i][j] ='0';
        dfs(grid,i+1,j,rows,cols);
        dfs(grid,i-1,j,rows,cols);
        dfs(grid,i,j+1,rows,cols);
        dfs(grid,i,j-1,rows,cols);
    }
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length; 
        int count =0;
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j] == '1'){
                    count ++;
                    dfs(grid,i,j,rows,cols);
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        NoOfIslands ni = new NoOfIslands();
        char[][] grid = {{'1','1','0','0','0'},
                         {'1','1','0','0','0'},
                         {'0','0','1','0','0'},
                         {'0','0','0','1','1'}};
        System.out.println(ni.numIslands(grid)); // Output: 3
    }
}