
class Solution {
    Boolean[][] dp;

    public boolean isMatch(String s, String p) {
        dp = new Boolean[s.length() + 1][p.length() + 1];
        return solve(0, 0, s, p);
    }

    boolean solve(int i, int j, String s, String p) {

        if (j == p.length()) {
            return i == s.length();
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        boolean first = i < s.length() &&
            (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');

        boolean ans;

        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            ans = solve(i, j + 2, s, p) ||
                  (first && solve(i + 1, j, s, p));
        } else {
            ans = first && solve(i + 1, j + 1, s, p);
        }

        return dp[i][j] = ans;
    }
}
