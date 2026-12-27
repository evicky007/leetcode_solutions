class Solution {
    public long findPermutationDifference(String s, String t) 
    {
        Map <Character , List<Integer>> mp = new HashMap<>();
        Map <Character , List<Integer>> map = new HashMap<>();
        Set <Character> set = new HashSet<>();
        int m = s.length();
        int n = t.length();

        for(int i =0;i<m;i++)
        {
            set.add(s.charAt(i));
            if(!mp.containsKey(s.charAt(i)))
            {
                mp.put(s.charAt(i),new ArrayList<>()); 
                mp.get(s.charAt(i)).add(i);
             }
            else
            {
               mp.get(s.charAt(i)).add(i);
            }
        }

        for(int i =0;i<n;i++)
        {
            if(!map.containsKey(t.charAt(i)))
            {
                map.put(t.charAt(i),new ArrayList<>()); 
                map.get(t.charAt(i)).add(i);
             }
            else
            {
               map.get(t.charAt(i)).add(i);
            }
        }
        

        long sum =0;
       
        for(char x : set)
            {
                 List<Integer> list1 = mp.get(x);
                 List<Integer> list2 = map.get(x);

                 for(int i = list1.size()-1 ;i>=0;i--)
                 {
                     sum += Math.abs(list1.get(i)-list2.get(i));
                 } 
            }
        return sum;
    }
}