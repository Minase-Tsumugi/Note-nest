package core;

/** Milestone 5: first line whose cumulative end is >= offset (offsets count from 1). */
public final class LineIndex {
    /** Returns a 0-based line, or ends.length if past the end. O(log n). */
    public static int lineOf(long[] ends, long offset, long[] ops) {
        int lo = 0, hi = ends.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            ops[0]++;
            if (ends[mid] < offset) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    public static int bruteLineOf(long[] ends, long offset, long[] ops) {
        for (int i = 0; i < ends.length; i++) {
            ops[0]++;
            if (ends[i] >= offset) return i;
        }
        return ends.length;
    }
}
