class Solution {
     int row ;
     int col ;

    class Node {
        int x ,y;

        Node (int x, int y){
            this.x=x;
            this.y=y;
        }
    }
    public void islandsAndTreasure(int[][] grid) {
        
         row = grid.length;
         col = grid[0].length;
         Queue<Node> qu = new LinkedList<>();
        for(int i =0; i< row; i++){
            for(int j=0; j< col;j++){
                // if val is 0 call bfs
                if(grid[i][j] ==0) {
                    qu.add(new Node(i, j));
                }
            }
        }
        bfs(grid, qu);
    }

    void bfs(int [][] grid, Queue<Node> qu){
        int []x= {-1,0,0,1};
        int []y= {0,1,-1,0};
    while(qu.size()>0){
        Node temp = qu.poll();
        for(int i=0;i<4;i++){
            if(temp.x+x[i]>=0 && temp.x+x[i]<row && temp.y+y[i] >=0 && temp.y + y[i] < col &&  grid[temp.x+x[i]][temp.y+y[i]]== 2147483647){
                grid[temp.x+x[i]][temp.y+y[i]]= grid[temp.x][temp.y] +1 ;
                qu.add(new Node(temp.x+x[i], temp.y +y[i]));
            }
        }
    }
    }
}
