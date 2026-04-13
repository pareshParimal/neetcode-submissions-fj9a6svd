class Solution {
    public boolean validTree(int n, int[][] edges) {

        if(edges.length != n-1){
            return false;
        }
        boolean []visited = new boolean[n];
        List<List<Integer>> graph = new ArrayList<>();

        for(int i =0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int [] edge :edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        Queue<Integer> qu = new LinkedList<>();
        qu.add(0);
        int count =0;
        while(!qu.isEmpty()){
            int num = qu.poll();
            count++;
            if(visited[num]){
                continue;
            }
            visited[num]=true;
            for(int node : graph.get(num)){
                if(!visited[node])
                qu.add(node);
            }
        }
        return count==n ;

    }
}
