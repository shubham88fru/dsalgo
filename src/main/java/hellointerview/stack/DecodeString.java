package hellointerview.stack;

import java.util.ArrayDeque;
import java.util.Deque;

//@link - https://leetcode.com/problems/decode-string/
//      - https://www.hellointerview.com/learn/code/stack/decode-string
public class DecodeString {
    public String decodeString(String s) {
        return revise(s);
    }

    /**
     * Decent but probably not the cleanest 
     * or optimal approach. Check online and 
     * HI solns if needed.
     * 
     * @param s
     * @return
     */
    private String revise(String s) {
        int n = s.length();

        //number stack
        Deque<Integer> nStack = new ArrayDeque<>();

        //string stack
        Deque<String> sStack = new ArrayDeque<>();

        int i = 0;
        while (i < n) {
            if (Character.isDigit(s.charAt(i))) {
                //keep track of num for repeatition.
                int num = 0;
                while (i < n && Character.isDigit(s.charAt(i))) {
                    num = (num*10) + (s.charAt(i) - '0');
                    i += 1;
                }

                nStack.addFirst(num);
            } else if (s.charAt(i) == '[') {
                sStack.addFirst("[");
                i += 1;
            } else if (s.charAt(i) == ']') {
                //pop and repeat value between [..]
                StringBuffer sb = new StringBuffer();
                while (!sStack.peekFirst().equals("[")) {
                    sb.insert(0, sStack.removeFirst());
                }
                sStack.removeFirst();
                sStack.addFirst(sb.toString().repeat(nStack.removeFirst())); //repeat `n` times.
                i += 1;
            } else {
                //add value between [..]
                StringBuffer sb = new StringBuffer();
                while (i < n && (!Character.isDigit(s.charAt(i)) && s.charAt(i) != ']')) {
                    sb.append(s.charAt(i));
                    i += 1;
                }
                sStack.addFirst(sb.toString());
            }

        }

        StringBuffer sb = new StringBuffer();
        while (!sStack.isEmpty()) {
            sb.insert(0, sStack.removeFirst());
        }

        return sb.toString();
    }
}
