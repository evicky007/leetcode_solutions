class Solution {
    public int minLights(int[] lights) 
    {
        int n = lights.length;
        int [] vis = new int[n+1];
        for(int i =0 ;i<n;i++)
        {
            if(lights[i] > 0)
            {
                int v = lights[i];
                int left = Math.max(0,i-v);
                int right = Math.min(n,i+v+1);
                vis[left]++;
                vis[right]--;
               
            }
        }
        vis[n]++;
        int count =0;
        int sum =0;
        int len =0;
       // System.out.println(Arrays.toString(vis));
        for(int i =0;i<n+1;i++)
        {
            sum+=vis[i];

            if(sum > 0)
            {
                count+= (len+2)/3;
                len=0;
            }
            else len++;
            
        }
        

        return count;

    }
}