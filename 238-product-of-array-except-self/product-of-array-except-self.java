class Solution {
    public int[] productExceptSelf(int[] nums) 
    {
        int [] PrefixProduct = new int [nums.length];
        int [] SuffixProduct = new int [nums.length];
    
        PrefixProduct[0] = 1;
        int product = 1;
        for(int i=0;i<nums.length-1;i++)
        {
           product*=nums[i];
           PrefixProduct[i+1] = product;
        }
        SuffixProduct[nums.length-1] = 1;
        product =1;
        for(int i = nums.length-2;i>=0;i--)
        {
           product*=nums[i+1];
           SuffixProduct [i] = product;
        }

        for(int i=0;i<nums.length;i++)
        {
            nums[i] = PrefixProduct[i] * SuffixProduct[i];
        }

        return nums;
    

    }
}