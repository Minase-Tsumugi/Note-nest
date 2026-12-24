package core;

/** Milestone 3: prefix sums. Queries are 0-based and inclusive. */
public final class ParagraphCounts {
    /** p[i] = words in the first i paragraphs. long avoids overflow. */
    public static long[] prefix(int[] words) {
        return prefix(words, new long[1]);          // app use: counter is ignored
    }

    /** Same, counting one operation per addition in ops[0]. */
    public static long[] prefix(int[] words, long[] ops) {
        long[] p = new long[words.length + 1];      // p[0] stays 0
        for (int i = 0; i < words.length; i++) {
            p[i + 1] = p[i] + words[i];             // running total
            ops[0]++;
        }
        return p;
    }

    public static long query(long[] p, int l, int r) {
        return query(p, l, r, new long[1]);
    }

    /** Same, counting the one subtraction in ops[0]. */
    public static long query(long[] p, int l, int r, long[] ops) {
        ops[0]++;
        return p[r + 1] - p[l];                     // total up to r minus total before l
    }

    /** Brute force; ops[0] counts additions. */
    public static long bruteQuery(int[] words, int l, int r, long[] ops) {
        long sum = 0;
        for (int i = l; i <= r; i++) {              // add each paragraph in the range
            sum += words[i];
            ops[0]++;
        }
        return sum;
    }
}
