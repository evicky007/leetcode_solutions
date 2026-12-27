class Solution {
    public long findPermutationDifference(String s, String t) 
    {
        int m = s.length();
        int n = s.length();

        List <Integer> [] arr = new ArrayList[26];
        for(int i=0;i<26;i++)
        {
            arr[i] = new ArrayList<>();
        }

        for (int i=0;i<m;i++)
        {
            int x = s.charAt(i)-'a';
            arr[x].add(i);
        }
        int count [] = new int[26];
        long ans =0;
        for(int i =0;i<n;i++)
        {
            int x = t.charAt(i)-'a';
            int pos =arr[x].get(count[x]);
            ans += Math.abs(i-pos);

            count[x]++;
        }

        return ans;
    }
}