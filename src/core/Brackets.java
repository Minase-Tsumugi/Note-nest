package core;

import java.util.Arrays;

/** Milestone 6: stack of open-bracket positions. O(n). */
public final class Brackets {
    /** Positions (0-based, increasing) of unmatched brackets. */
    public static int[] unmatched(String s) {
        int[] stack = new int[s.length()];
        int top = 0;
        boolean[] bad = new boolean[s.length()];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ("([{".indexOf(c) >= 0) {
                stack[top++] = i;
            } else if (")]}".indexOf(c) >= 0) {
                if (top > 0 && "([{".indexOf(s.charAt(stack[top - 1])) == ")]}".indexOf(c)) top--;
                else bad[i] = true;               // closer with no partner
            }
        }
        while (top > 0) bad[stack[--top]] = true; // openers never closed
        int[] out = new int[s.length()];
        int n = 0;
        for (int i = 0; i < s.length(); i++) if (bad[i]) out[n++] = i;
        return Arrays.copyOf(out, n);
    }

    public static boolean balanced(String s) {
        return unmatched(s).length == 0;
    }
}
