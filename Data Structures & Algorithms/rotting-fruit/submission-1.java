class Solution {
    int row, col,temp=0 ;

    class Node{
        int x, y,val;

        Node (int x, int y, int val){
            this.x=x;
            this.y =y;
            this.val =val;
        }
    }

    public int orangesRotting(int[][] grid) {

        Queue<Node> qu = new LinkedList<>();

        row = grid.length;
        col = grid[0].length;
        for(int i =0; i< row;i++ ){
            for(int j=0;j<col;j++){
                if(grid[i][j]==2){
                    qu.add(new Node(i,j,0));
                }
            }
        }

        bfs(grid,qu);
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }

        return temp;
        //return max
        
    }

    void bfs(int[][] grid, Queue<Node> qu){

        int x[]={-1,0,0,1};
        int y[]={0,1,-1,0};

        while(qu.size()>0){
            Node node = qu.poll();

            for(int i=0;i<4;i++){
                if(node.x + x[i] >=0 && node.x+ x[i] <row && node.y+y[i] >=0 && node.y+y[i]<col && grid[node.x+x[i]][node.y+y[i]]==1){
                    grid[node.x+x[i]][node.y+y[i]]=2;
                    temp = Math.max(temp,node.val+1);
                    qu.add(new Node(node.x+x[i],node.y+y[i],node.val+1));

                }
            }

        }
    }
}
