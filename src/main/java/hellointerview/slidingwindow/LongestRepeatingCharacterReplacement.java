package hellointerview.slidingwindow;

import java.util.HashMap;
import java.util.Map;

//@link - https://leetcode.com/problems/longest-repeating-character-replacement/
//      - https://www.hellointerview.com/learn/code/sliding-window/longest-repeating-character-replacement
public class LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        // Your code goes here
        return revise(s, k);
    }

    /**
     *  Based on my prior solution @see {@link ptrn.slidingwindow.LongestRepeatingCharacterReplacement}.
        However, the mystery over why we don't need to update `maxFreq`
        when releasing the window, still remains at large.
        Check HI's soln as well.
     */
    private int revise(String s, int k) {
        int n = s.length(), l = 0, r = 0, maxFreq = 0, maxLen = 0;
        Map<Character, Integer> freq = new HashMap<>();

        while (r < n) {
            while (r < n && ( (r-l+1) - Math.max(maxFreq, freq.getOrDefault(s.charAt(r), 0)+1) ) <= k) {
                char ch = s.charAt(r);
                freq.put(ch, freq.getOrDefault(ch, 0)+1);
                maxFreq = Math.max(maxFreq, freq.get(ch));
                r += 1;
            }

            maxLen = Math.max(maxLen, r-l);
            char toRem = s.charAt(l);
            freq.put(toRem, freq.get(toRem)-1);
            l += 1;

        }

        return maxLen;
    }
}
