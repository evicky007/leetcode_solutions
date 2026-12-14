class Solution {
    public int shipWithinDays(int[] nums, int days) 
    {
        int right =0 ;
        int left = Integer.MIN_VALUE;
        for(int x: nums)
        {
            right+=x;
            if(left<x) left=x;
        }
       
        while(left<right)
        {
           int max_cap = left + (right - left)/2;
           int sum=0,count=0;
           for(int x:nums)
           {
              if(sum+x <= max_cap) sum+=x;
              else
              {
                 count++;
                 sum=x;
              }
              if(max_cap==14)  System.out.println(count);
           }
           if(sum!=0) count++;
           //System.out.println(count);
            //System.out.println(max_cap);
           

           if(count>days)
           {
             left=max_cap+1;
           }
           else
           {
             right=max_cap;
           }
        }

         return right;
    }
}