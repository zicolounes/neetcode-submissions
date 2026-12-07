class Solution {
    public int numIslands(char[][] grid) {
        int sum = 0;
        for(int i = 0; i < grid.length;i++){
            for(int j = 0; j < grid[i].length;j++){
                
                if(grid[i][j] == '1'){
                    
                    sum++;
                    dfs(grid, i, j);
                    
                }
            }
        } 

        for(int i = 0; i < grid.length;i++){
            for(int j = 0; j < grid[i].length;j++){
                System.out.print(grid[i][j]);
            }
            System.out.println();
        }

        
          
        return sum;
    }
    public void dfs(char[][] grid, int r, int c){
        if(r >= grid.length || r < 0 || c < 0 || c >= grid[r].length || grid[r][c] == '0' ){
            return;
        }


        grid[r][c] = '0';

        dfs(grid, r-1,c);
        dfs(grid, r+1,c);
        dfs(grid, r,c+1);
        dfs(grid, r,c-1);

    }
}
