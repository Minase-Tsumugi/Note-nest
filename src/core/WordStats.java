package core;

import java.util.HashMap;
import java.util.Map;

/** Milestone 1: most used word. Ids are 0..n. Ties go to the smallest id. */
public final class WordStats {
    /** Returns {id, count, distinct}; {-1, 0, 0} for empty input. O(n + maxId). */
    public static int[] top(int[] ids) {
        int max = -1;
        for (int id : ids) max = Math.max(max, id);
        int[] count = new int[max + 1];          // count[id] = times seen
        for (int id : ids) count[id]++;
        int best = -1, bestCount = 0, distinct = 0;
        for (int id = 0; id <= max; id++) {
            if (count[id] > 0) distinct++;
            if (count[id] > bestCount) { best = id; bestCount = count[id]; }
        }
        return new int[] {best, bestCount, distinct};
    }

    /** Collection version: same answer, O(n) on average. */
    public static int[] topWithMap(int[] ids) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int id : ids) count.merge(id, 1, Integer::sum);
        int best = -1, bestCount = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int id = e.getKey(), c = e.getValue();
            if (c > bestCount || (c == bestCount && id < best)) { best = id; bestCount = c; }
        }
        return new int[] {best, bestCount, count.size()};
    }
}
