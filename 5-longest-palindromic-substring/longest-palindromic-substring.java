// class Solution
//  {
//     public String longestPalindrome(String s) 
//     {
//        int n  = s.length();
//        boolean dp [][] = new boolean [n][n];
//        int [] ans = new int[] {0,0};

//        for(int i=0;i<n;i++)
//        {
//           dp[i][i] = true;
//        }

//        for(int i=0;i<n-1;i++)
//        {
//          if(s.charAt(i) == s.charAt(i+1)) 
//          {
//             dp[i][i+1]=true;
//             ans[0]=i;
//             ans[1]=i+1;
//          }
//        }

//        for(int i=2;i<n;i++)
//        {
//          for(int j=0;j<n-i;j++)
//          {
//             if(s.charAt(j)==s.charAt(j+i) && dp[j+1][j+i-1]==true)
//             {
//                 dp[j][j+i]=true;
//                 ans[0]=j;
//                 ans[1]=j+i;
//             }
//          }

//        }

//        return s.substring(ans[0],ans[1]+1);
//     }
// }
class Solution {
    public String longestPalindrome(String s) {
        if ( s.length() == 0) {
            return "";
        }

        int start = 0;
        int end = 0;
        int max =0;

        for (int i = 0; i < s.length(); i++) {
            int odd = expandAroundCenter(s, i, i);
            int even = expandAroundCenter(s, i, i + 1);
            int max_len = Math.max(odd, even);

            if (max_len > max) {
                start = i - (max_len - 1) / 2;
                end = i + max_len / 2;
                max=max_len;
            }
        }

        return s.substring(start, end + 1);        
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }    
}