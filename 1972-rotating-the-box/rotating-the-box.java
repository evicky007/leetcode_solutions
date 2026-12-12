class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) 
    {
         int m = boxGrid.length;
         int n = boxGrid[0].length;
         char ans [][] = new char[n][m];

         for(int i=0;i<m;i++)
         {
            int left = n-1;
            int right = n-1;
            

            while(left>=0)
            {
                
                if(boxGrid[i][left]=='*')
                {
                    left--;
                    right=left;
                }
                else if(boxGrid[i][right] == '#')
                {
                    right--;
                    left--;
                }
                else if(boxGrid[i][left] == '.')
                {
                    left--;
                }
                else
                {
                    boxGrid[i][left] = '.';
                    boxGrid[i][right] = '#';
                    left--;
                    right--;
                }

            }
         }
         for(int i=0;i<n;i++)
         {
            for(int j=0;j<m;j++)
            {
                 ans[i][m-j-1] = boxGrid[j][i];
            }
         }

         return ans;


    }
}