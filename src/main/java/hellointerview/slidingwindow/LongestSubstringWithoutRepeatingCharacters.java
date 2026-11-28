package hellointerview.slidingwindow;

import java.util.HashMap;
import java.util.Map;

//@link - https://leetcode.com/problems/longest-substring-without-repeating-characters/
//      - https://www.hellointerview.com/learn/code/sliding-window/longest-substring-without-repeating-characters
public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        // return optimal(s);
        // return moreOptimal(s);
        return evenMoreOptimal(s);
    }

    private int evenMoreOptimal(String s) {
        int n = s.length(), l=0, r=0, maxLen = 0;
        Map<Character, Integer> mp = new HashMap<>();

        while (r < n) {
            while (r < n && (!mp.containsKey(s.charAt(r)) || mp.get(s.charAt(r)) < l)) {
                mp.put(s.charAt(r), r);
                maxLen = Math.max(maxLen, r-l+1);
                r += 1;
            }

            if (r < n) {
                l = mp.get(s.charAt(r)) + 1;
            }
        }

        return maxLen;
    }

    private int moreOptimal(String s) {
        int n = s.length(), l=0, r=0, maxLen = 0;
        Map<Character, Integer> mp = new HashMap<>();

        while (r < n) {
            while (r < n && (!mp.containsKey(s.charAt(r)) || mp.get(s.charAt(r)) < l)) {
                mp.put(s.charAt(r), r);
                maxLen = Math.max(maxLen, r-l+1);
                r += 1;
            }


            l += 1;
        }

        return maxLen;
    }

    private int optimal(String s) {
        int n = s.length(), l=0, r=0, maxLen = 0;
        Map<Character, Integer> mp = new HashMap<>();

        while (r < n) {
            while (r < n && !mp.containsKey(s.charAt(r))) {
                mp.put(s.charAt(r), r);
                maxLen = Math.max(maxLen, r-l+1);
                r += 1;
            }


            mp.remove(s.charAt(l));
            l += 1;
        }

        return maxLen;
    }
}
