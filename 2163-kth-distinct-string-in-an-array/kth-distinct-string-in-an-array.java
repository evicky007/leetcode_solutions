class Solution {
    public String kthDistinct(String[] arr, int k) 
    {
       List<String> list = new ArrayList<>();
       Set <String > set = new HashSet<>();
        int count =0;

        for(int i =0;i<arr.length;i++)
        {
            if(!list.contains(arr[i]) && !set.contains(arr[i]))
            {
                list.add(arr[i]);
            }
            else
            {
                list.remove(arr[i]);
                set.add(arr[i]);
            }
        }

        System.out.println(list);
        if(list.size()>=k) return list.get(k-1);
        return "";
        
    }
}