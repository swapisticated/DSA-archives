package dfs;

public class NumberOfEnclaves {

    public static void main(String[] args) {
        int[][] grid = {
                {0,0,0,0},
                {1,0,1,0},
                {0,1,1,0},
                {0,0,0,0}
        };

        NumberOfEnclaves obj = new NumberOfEnclaves();
        int result = obj.numEnclaves(grid);
        System.out.println("Enclaves: " + result);
    }

    public int numEnclaves(int[][] grid) {
        // Step 1: Remove all land cells that can reach boundary
        // Step 2: Count remaining 1s (these are enclaves)

        int m = grid.length;
        int n = grid[0].length;

        //can also skip visited array, just make 3 parameters for dfs, and keep changing 1 -> 0 for every visited
        boolean[][] visited = new boolean[m][n];

        //top boundary
        for(int j = 0; j < n; j++){
            dfs(grid,  visited, 0, j);
        }
        //bottom
        for(int j =0; j < n; j++ ){
            dfs(grid, visited, m-1, j);
        }
        //left
        for(int i = 0; i < m; i++){
            dfs(grid, visited, i,0);
        }
        //right
        for(int i = 0; i < m; i++){
            dfs(grid, visited, i, n-1);
        }

        int count =0;
        for(int r = 0; r < m; r++){
            for(int c = 0; c <n ;c++){
                if(grid[r][c]==1){
                    count++;
                }
            }
        }

        return count;
    }

    public static void dfs(int[][] grid, boolean[][] visited, int r, int c){
        // dfs init
        int m = grid.length;
        int n = grid[0].length;

        //base call
        // if r < 0 or r >= m or c < 0 or c >= n → return
        // if grid[r][c] == 0 or cell is visited → return
        if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c]==0) return;

        //mark cell as visited
        visited[r][c] = true;
        grid[r][c] = 0;

        dfs(grid, visited, r-1,c);
        dfs(grid, visited, r+1,c);
        dfs(grid, visited, r,c-1);
        dfs(grid, visited, r,c+1);
    }
}
