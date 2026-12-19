class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) 
    {
        int [] dup = new int [arr.length];

        for(int i = 0 ;i <arr.length;i++)
        {
            dup[i] = Math.abs(arr[i]-x);
        
        }
         int start = 0;
         int sum =0;
         int min = Integer.MAX_VALUE;

        for(int i =0;i<=arr.length-k;i++)
        {
            sum = dup[i];
            for(int j = 1;j<k;j++)
            {
                sum+= dup[i+j];
            }
            if(sum<min)
            {
                start = i;
                min = sum;
            }
        }
        List <Integer> list = new ArrayList<>();
        for(int i =start;i<start+k;i++)
        {
            list.add(arr[i]);
        }

        return list;
    }
}    