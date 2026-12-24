package core;

import java.util.ArrayDeque;
import java.util.Deque;

/** Milestone 6: stack of open-bracket positions. O(n). */
public final class Brackets {
    private static final String OPEN = "([{";
    private static final String CLOSE = ")]}";

    /** Positions (0-based, increasing) of unmatched brackets. */
    public static int[] unmatched(String s) {
        int[] stack = new int[s.length()];          // positions of open brackets
        int top = 0;                                // current stack size
        int[] waiting = new int[3];                 // open brackets of each type on the stack
        boolean[] bad = new boolean[s.length()];    // true = highlight this position
        for (int i = 0; i < s.length(); i++) {
            int open = OPEN.indexOf(s.charAt(i));
            int close = CLOSE.indexOf(s.charAt(i));
            if (open >= 0) {
                stack[top++] = i;                   // push the opener
                waiting[open]++;
            } else if (close >= 0) {
                if (waiting[close] == 0) {          // no partner anywhere: skip this closer
                    bad[i] = true;
                    continue;
                }
                while (OPEN.indexOf(s.charAt(stack[top - 1])) != close) {
                    int p = stack[--top];           // opener above the partner never closed
                    bad[p] = true;
                    waiting[OPEN.indexOf(s.charAt(p))]--;
                }
                top--;                              // pop the matching opener
                waiting[close]--;
            }
        }
        while (top > 0) bad[stack[--top]] = true;   // openers left at the end
        int n = 0;
        for (boolean b : bad) if (b) n++;           // count, then collect positions
        int[] out = new int[n];
        for (int i = 0, j = 0; i < s.length(); i++) if (bad[i]) out[j++] = i;
        return out;
    }

    public static boolean balanced(String s) {
        return unmatched(s).length == 0;
    }

    /** Collection version: ArrayDeque used as the stack. */
    public static boolean balancedDeque(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (OPEN.indexOf(c) >= 0) stack.push(c);
            int close = CLOSE.indexOf(c);
            // a closer needs a matching opener on top
            if (close >= 0 && (stack.isEmpty() || stack.pop() != OPEN.charAt(close))) return false;
        }
        return stack.isEmpty();                     // nothing may be left open
    }
}
