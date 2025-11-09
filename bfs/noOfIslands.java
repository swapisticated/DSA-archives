package bfs;

import java.util.LinkedList;
import java.util.Queue;

public class noOfIslands {
    //loop over grid
    //if land found -> dfs/bfs
    //sink island (convert to water)
    //count islands

    //land 1, water 0

    public static void main(String[] args) {

        //step 1 - create grid
        char[][] grid = {
                {'1','1','0','0','0'},
                {'1','1','0','0','0'},
                {'0','0','1','0','0'},
                {'0','0','0','1','1'}
        };

        //step 2 - create object of class
        noOfIslands solve = new noOfIslands();

        //step 3 - call no. of island method
        int count = solve.noOfIsland(grid);

        //print
        System.out.println("no. of islands:" + count);


    }

    public int noOfIsland(char[][] grid){

        int count = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j]=='1'){
                    count++;
                    bfs(grid,i,j);
                }
            }
        }
        return count;
    }

    public void bfs(char[][] grid, int i, int j){

        //make queue
        Queue<int[]> q = new LinkedList<>();

        //fill queue with initial value i,j
        q.offer(new int[]{i,j});

        //mark start as visited
        grid[i][j] = '0';

        //make direction array
        int[][] dirs = {{1,0},{-1,0},{0,-1},{0,1}};
        //until q is not empty
        while(!q.isEmpty()){
            //process individual cells
            int[] cell = q.poll();
            int r = cell[0];
            int c = cell[1];

          for(int[] d : dirs){
              int nr = r + d[0];
              int nc = c + d[1];

              //boundary check?
              if(nr>=0 && nc >=0 && nr< grid.length && nc <grid[0].length && grid[nr][nc] == '1') {

                  //if in bounds, add to q, sink island i.e. mark visited
                  q.offer(new int[]{nr, nc});
                  grid[nr][nc]= '0';
              }

          }
        }

    }
}