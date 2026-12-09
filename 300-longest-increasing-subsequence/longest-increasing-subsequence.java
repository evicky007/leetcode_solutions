// class Solution 
// {
   /* public int lengthOfLIS(int[] nums)
    {
       return subseq(nums,0,-1);
     
    }

    public int subseq(int [] nums ,int curr,int prev)
    {
        
       if(curr==nums.length) return 0;

       int not_take = subseq(nums,curr+1,prev);
       int take = 0;

       if(prev == -1 || nums[curr] > nums[prev])
       {
          take = 1+ subseq(nums,curr+1,curr);
       }
       
       return Math.max(take,not_take);

       


    }*/

//     public int lengthOfLIS(int[] nums)
//     {
//         int n = nums.length;
//        int dp [] = new int[n];
//        for(int i = 0;i<n;i++)
//        {
//           dp[i] = 1;
//        }

//        for(int i=0;i<n;i++)
//        {
//           for(int j=0;j<i;j++)
//           {
//               if(nums[i]>nums[j] && dp[i]<dp[j]+1)
//               dp[i]=dp[j]+1;
//           }
//        }
//        int max = 1;
//        for(int i=0;i<n;i++)
//        {
//           if(max<dp[i]) max=dp[i];
//        }

//        return max;
//     }
// }     


class Solution {
    public int lengthOfLIS(int[] nums) {

        int n = nums.length;

        int[] tails = new int[n];

        int size = 0;

        for (int x : nums) {

            int left = 0;
            int right = size;

            while (left < right) {

                int mid = left + (right - left) / 2;

                if (tails[mid] < x) {
                    left = mid + 1;
                }
                else {
                    right = mid;
                }
            }

            tails[right] = x;

            if (left == size) {
                size++;
            }
        }

        return size;
    }
}