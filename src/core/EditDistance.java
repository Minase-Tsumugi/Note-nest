package core;

/** Milestone 2: edit distance. O(nm) time, O(m) space. */
public final class EditDistance {
    public static int distance(String a, String b) {
        int[] prev = new int[b.length() + 1];
        int[] cur = new int[b.length() + 1];
        for (int j = 0; j <= b.length(); j++) prev[j] = j;   // j insertions
        for (int i = 1; i <= a.length(); i++) {
            cur[0] = i;                                       // i deletions
            for (int j = 1; j <= b.length(); j++) {
                int replace = prev[j - 1] + (a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1);
                int delete = prev[j] + 1;
                int insert = cur[j - 1] + 1;
                cur[j] = Math.min(replace, Math.min(delete, insert));
            }
            int[] t = prev; prev = cur; cur = t;              // reuse rows
        }
        return prev[b.length()];
    }
}
