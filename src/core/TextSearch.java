package core;

/** Milestone 4: KMP. Overlapping matches are counted. ops[0] counts character comparisons. */
public final class TextSearch {
    public static int count(String text, String term, long[] ops) {
        int m = term.length();
        if (m == 0) return 0;
        int[] fail = new int[m];                 // longest proper prefix that is also a suffix
        for (int i = 1, k = 0; i < m; i++) {
            while (k > 0 && !same(term, i, term, k, ops)) k = fail[k - 1];
            if (same(term, i, term, k, ops)) k++;
            fail[i] = k;
        }
        int found = 0;
        for (int i = 0, k = 0; i < text.length(); i++) {
            while (k > 0 && !same(text, i, term, k, ops)) k = fail[k - 1];
            if (same(text, i, term, k, ops)) k++;
            if (k == m) { found++; k = fail[k - 1]; }
        }
        return found;
    }

    public static int bruteCount(String text, String term, long[] ops) {
        int m = term.length(), found = 0;
        if (m == 0) return 0;
        for (int i = 0; i + m <= text.length(); i++) {
            int j = 0;
            while (j < m && same(text, i + j, term, j, ops)) j++;
            if (j == m) found++;
        }
        return found;
    }

    private static boolean same(String a, int i, String b, int j, long[] ops) {
        ops[0]++;
        return a.charAt(i) == b.charAt(j);
    }
}
