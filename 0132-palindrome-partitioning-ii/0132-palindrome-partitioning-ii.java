class Solution {

    Boolean pal[][]; // Added

    boolean isPalindrome(String s, int i, int j) {
        if (i >= j) return true;

        if (pal[i][j] != null) return pal[i][j];

        return pal[i][j] = s.charAt(i) == s.charAt(j)
                         && isPalindrome(s, i+1, j-1);
    }

    int partition(String s, int i, int j, int dp[][]) {
        if (i >= j) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        if (isPalindrome(s,i,j)) return dp[i][j] = 0;

        int min = Integer.MAX_VALUE;

        for (int k=i; k<=j-1; k++) {

            // Changed only this part of the loop
            if (isPalindrome(s,i,k)) {
                int temp = partition(s,k+1,j,dp) + 1;
                min = Math.min(min,temp);
            }
        }

        return dp[i][j] = min;
    }

    public int minCut(String s) {
        int dp[][] = new int[s.length()+1][s.length()+1];

        pal = new Boolean[s.length()][s.length()];

        for (int x[] : dp) {
            Arrays.fill(x,-1);
        }

        return partition(s,0,s.length()-1,dp);
    }
}