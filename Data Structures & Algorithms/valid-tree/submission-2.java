class Solution {
    public boolean validTree(int n, int[][] edges) {

        if(edges.length != n-1){
            return false;
        }

        int[] parent = new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }

        for(int [] edge :edges){

            int root1=find(edge[0], parent);
            int root2=find(edge[1], parent);
            if(root1 == root2){
                return false;
            }
            
            parent[root1]=root2;
        }

    return true;

    }

    int find(int node, int[] parent){
        if(parent[node]!=node){
            parent[node]= find(parent[node],parent);
        }

        return parent[node];
    }
}
