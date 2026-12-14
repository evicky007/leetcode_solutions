class Solution {
    public boolean canBeEqual(int[] target, int[] arr)
    {
         if( target.length != arr.length) return false;
         Map<Integer,Integer> mp =  new HashMap<>();
         int sum=0;
         Arrays.sort(target);
         Arrays.sort(arr);


         for(int i=0;i<target.length;i++)
         {
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
            if(arr[i] != target[i])  return false;
            sum ^= (arr[i]^target[i]);
         }
          
        return true;
    }
}