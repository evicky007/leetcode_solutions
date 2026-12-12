class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) 
    {
         int m = boxGrid.length;
         int n = boxGrid[0].length;
         char ans [][] = new char[n][m];

         for(int i=0;i<m;i++)
         {
            int left = n-2;
            int right = n-1;
            

            while(left>=0)
            {
                while(right>=0 && boxGrid[i][right] == '*')
              {
                 left--;
                right--;
              }
               if(left<0) break;
                if(boxGrid[i][left] == '*')
                {
                    left-=2;
                    right=left+1;
                }
                else if(left<right-1 && boxGrid[i][right] == '#') right--;
                else if(boxGrid[i][left]=='.')
                {
                    left--;
                }
               
                else if(boxGrid[i][left] == '#' && boxGrid[i][right] == '.')
                {
                    boxGrid[i][left] ='.';
                    boxGrid[i][right]= '#';
                    left--;
                    right--;

                }
                else
                {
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