class Solution {
    public int countComponents(int n, int[][] edges) {

        int components = n;

        int[]parent = new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }

        for(int []edge : edges){
            int root1 = find(edge[0], parent);
            int root2= find(edge[1],parent);

            if(root1!=root2){
                components--;
            }
            parent[root1]=root2;
        }
        return components;

    }

    int find(int node, int[]parent){
        if(parent[node]!=node){
            parent[node]=find(parent[node],parent);
        }
        return parent[node];
    }
}
