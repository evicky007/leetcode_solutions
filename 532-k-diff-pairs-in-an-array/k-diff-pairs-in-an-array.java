class Solution 
{
    public int findPairs(int[] nums, int k) 
    {
        Arrays.sort(nums);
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
    }
}