package core;

/** Milestone 3: prefix sums. Queries are 0-based and inclusive. */
public final class ParagraphCounts {
    /** p[i] = words in the first i paragraphs. long avoids overflow. */
    public static long[] prefix(int[] words) {
        long[] p = new long[words.length + 1];
        for (int i = 0; i < words.length; i++) p[i + 1] = p[i] + words[i];
        return p;
    }

    public static long query(long[] p, int l, int r) {
        return p[r + 1] - p[l];
    }

    /** Brute force; ops[0] counts additions. */
    public static long bruteQuery(int[] words, int l, int r, long[] ops) {
        long sum = 0;
        for (int i = l; i <= r; i++) { sum += words[i]; ops[0]++; }
        return sum;
    }
}
