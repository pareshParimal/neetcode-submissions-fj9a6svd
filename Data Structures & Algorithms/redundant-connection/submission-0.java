class Solution {
        public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;
        int[] parents = new int[n+1];
        Stack<int[]> stk = new Stack<>();

        for(int i=1;i<=n;i++){
            parents[i]= i;
        }
        for(int []edge :edges){
            int root1 = find(edge[0],parents);
            int root2 = find(edge[1],parents);

            if(root1==root2){
                stk.push(new int[]{edge[0],edge[1]});
            }

            parents[root1]=root2;
        }
        return stk.peek();
    }

    int find(int node, int[] parents){
        if(parents[node]!=node){
            parents[node]= find(parents[node], parents);
        }

        return parents[node];
    }
}
