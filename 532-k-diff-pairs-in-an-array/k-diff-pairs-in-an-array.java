class Solution 
{
    public int findPairs(int[] nums, int k) 
    {
       /* Arrays.sort(nums);
        int left =0,right = 1;
        int count = 0;

        while (right < nums.length)
        {
            if( left == right)
            {
                right++;
                continue;
            }

            int diff = nums[right]-nums[left];

            if(diff<k) right++;
            else if(diff>k) left++;

            else
            {
                count++;
                int left_ref = nums[left];
                int right_ref = nums[right];
                while(right<nums.length && nums[right] == right_ref)
                {
                    right++;
                }
                while(left< nums.length && nums[left] == left_ref)
                {
                    left++;
                }
            }
        }
            
            return count;
            */
          
          Set <Integer> set = new HashSet<>();
          int n = nums.length;
          for(int x:nums)
          {
            set.add(x);
          }  
          if (k==0)
          {
            int count=0;
             Map <Integer,Integer> map = new HashMap<>();
             for(int x :nums)
             {
                map.put(x,map.getOrDefault(x,0)+1);
                
             }
             for(int x:map.values())
             {
                if(x!=1) count++;
             }
             return count;
          }
          int count=0;
          for(int x:set)
          {
             if(set.contains(x+k)) count++;
          }

          return count;
    }
}