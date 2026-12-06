package hellointerview.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

//@link - https://leetcode.com/problems/valid-parentheses/
//      - https://www.hellointerview.com/learn/code/stack/valid-parentheses
public class ValidParentheses {
    public boolean isValid(String s) {
        return revise(s);
    }

    private boolean revise(String s) {
        int n = s.length();

        Map<Character, Character> mp = new HashMap<>();
        mp.put('(', ')');
        mp.put('{', '}');
        mp.put('[', ']');

        Deque<Character> stack = new ArrayDeque<>();
        for (int i=0; i<n; i++) {
            char ch = s.charAt(i);

            if (mp.containsKey(ch)) stack.addFirst(ch);
            else if (stack.isEmpty() || mp.get(stack.peekFirst()) != ch) return false;
            else stack.removeFirst();

        }

        return stack.isEmpty();
    }
}
