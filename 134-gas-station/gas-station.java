class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) 
    {
      
        int gasamount =0 , costamount = 0;
        int n = gas.length;
        for (int i =0;i<n;i++)
        {
            gasamount+= gas[i];
            costamount += cost[i];
        }
        if(gasamount < costamount) return -1;

        int sum =0;
        int start =0;
        for (int i=0;i<n;i++)
        {
            sum += gas[i] - cost[i];
            if(sum<0)
            {
                sum =0;
                start=i+1;
            }
        }

        return start;


        
    }
}