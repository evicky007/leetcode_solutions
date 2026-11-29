class Solution {
    public int arrangeCoins(int n)
    {
       
        int count=0;
        int check = n;

        while(check!=0)
        {
            count++;
            if(check >=count) check-=count;
            else return count-1;
        }

        

        return count;
    }
}