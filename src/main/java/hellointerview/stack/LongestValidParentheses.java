package hellointerview.stack;

//@link - https://leetcode.com/problems/longest-valid-parentheses/
//      - https://www.hellointerview.com/learn/code/stack/longest-valid-parentheses
public class LongestValidParentheses {
    public int longest_valid_parentheses(String s) {
        return revise(s);
    }

    /**
     * This approach is based on a prior
     * solution @see {@link lc_potd.LongestValidParentheses}.
     * This is a two pass solution though, so probably not the
     * most optimized solution.
     *
     * This is originally a stack problem, so check stack
     * based solution if this is FAQ for a company.
     */
    private int revise(String s) {
        int n = s.length();

        int l=0, o=0, c=0, maxLen = 0;
        for (int i=0; i<n; i++) {
            char ch = s.charAt(i);
            if (ch == '(') o += 1;
            else c += 1;

            if (c > o) {
                c = 0;
                o = 0;
                l = i+1;
            } else if (o == c) {
                maxLen = Math.max(maxLen, i-l+1);
            }

        }

        int r = n-1;
        o=0;
        c=0;
        for (int i=n-1; i>=0; i--) {
            char ch = s.charAt(i);
            if (ch == '(') o += 1;
            else c += 1;

            if (c < o) {
                c = 0;
                o = 0;
                r = i-1;
            } else if (o == c) {
                maxLen = Math.max(maxLen, r-i+1);
            }

        }

        return maxLen;
    }
}
