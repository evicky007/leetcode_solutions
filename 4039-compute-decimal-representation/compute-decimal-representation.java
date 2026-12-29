class Solution {
    public int[] decimalRepresentation(int n) 
    {
        String s = String.valueOf(n);
        int count =0;
        for(int i=0;i<s.length();i++) if(s.charAt(i) != '0') count++;
        int [] result = new int [count];
        int j =0;
        for(int i=0;i<s.length();i++)
        {

            int val = s.charAt(i)-'0';
            if(val!=0)
            result[j++]=val*((int)Math.pow(10,s.length()-i-1));

        }
        return result;
    }
}