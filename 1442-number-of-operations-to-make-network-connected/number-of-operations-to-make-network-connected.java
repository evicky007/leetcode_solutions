class Solution {
    public int findParent(int u , int[]parent)
    {
        if(parent[u] == u) return u;
        return parent[u] = findParent(parent[u],parent);
    }

    public void union(int pu , int pv , int [] rank,int [] parent)
    {
        if(rank[pv] < rank[pu] ) parent[pv] = pu;
        else if(rank[pu] < rank[pv]) parent[pu] = pv;
        else
        {
            parent[pv] = pu;
            rank[pu] ++;
        }
    }
    public int makeConnected(int n, int[][] connections) 
    {
        int [] parent = new int [n];
        int [] rank = new int[n];
        for(int i =0;i<n;i++) parent[i] = i;
        int extra =0;

        for(int []edges : connections)
        {
            int pu = findParent(edges[0],parent);
            int pv = findParent(edges[1],parent);

            if(pv == pu) extra++;
            else
            {
                union(pu,pv,rank,parent);
            }
        }

        int comp = 0;
        for(int i =0;i<n;i++)
        {
            if(parent[i] == i) comp++;
        }

        if(extra >= comp-1) return comp-1;
        else return -1; 
         
    }
}