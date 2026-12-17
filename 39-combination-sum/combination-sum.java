class Solution {
    public void count(int[] arr, int target , int index ,List<List<Integer>> ans,List<Integer> temp ,int sum)
    {
        if(sum == target) 
        {
            ans.add(new ArrayList<>(temp));
            return;
            
        }
        if(index==arr.length)
        {
            return ;
        }

        if(sum+arr[index] <=target)
        {
            temp.add(arr[index]);
            count(arr,target,index,ans,temp,sum+arr[index]);
            temp.remove(temp.size()-1);
        }
        
        count(arr,target,index+1,ans,temp,sum);
    }
    public List<List<Integer>> combinationSum(int[] cd, int target) 
    {

       List<List<Integer>> ans = new ArrayList<>();
       List<Integer> temp =  new ArrayList<>();
       int sum = 0;
       count(cd,target,0,ans,temp,sum);
       return ans; 
        
    }
}