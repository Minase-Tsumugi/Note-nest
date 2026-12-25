import core.*;
import input.Document;
import input.Generator;
import java.util.Arrays;

/** Worked examples, edge cases, then operation counts. */
public final class TestSuite {
    private static int passed, failed;

    private static void check(String name, Object expected, Object actual) {
        if (String.valueOf(expected).equals(String.valueOf(actual))) passed++;
        else { failed++; System.out.println("FAIL " + name + ": expected " + expected + ", got " + actual); }
    }

    private static String s(int[] a) { return Arrays.toString(a); }

    public static void main(String[] args) {   // lets Java start this class directly
        System.exit(run() ? 0 : 1);            // exit code 0 = passed, 1 = failed
    }

    public static boolean run() {
        passed = failed = 0;
        int[] ids = {7, 3, 7, 1, 3, 7, 2};
        check("top", "[7, 3, 4]", s(WordStats.top(ids)));
        check("topMap", "[7, 3, 4]", s(WordStats.topWithMap(ids)));
        check("top empty", "[-1, 0, 0]", s(WordStats.top(new int[0])));
        check("top single", "[0, 1, 1]", s(WordStats.top(new int[] {0})));
        check("top tie", "[1, 2, 2]", s(WordStats.topWithMap(new int[] {2, 1, 2, 1})));

        check("edit", 1, EditDistance.distance("algoritm", "algorithm"));
        check("edit empty", 3, EditDistance.distance("", "abc"));
        check("edit same", 0, EditDistance.distance("aa", "aa"));

        long[] p = ParagraphCounts.prefix(new int[] {120, 85, 240, 60, 175});
        check("range 1-3", 385, ParagraphCounts.query(p, 1, 3));
        check("range 0-4", 680, ParagraphCounts.query(p, 0, 4));
        long[] big = ParagraphCounts.prefix(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE});
        check("range big", 4294967294L, ParagraphCounts.query(big, 0, 1));

        long[] ops = new long[1];
        check("find", 4, TextSearch.count("abracadabra abracadabra", "abra", ops));
        check("find overlap", 3, TextSearch.count("aaaa", "aa", ops));
        check("find empty text", 0, TextSearch.count("", "a", ops));
        check("find empty term", 0, TextSearch.count("a", "", ops));

        long[] ends = {40, 95, 130, 180, 260};
        check("offset", 3, LineIndex.lineOf(ends, 140, ops));
        check("offset on end", 0, LineIndex.lineOf(ends, 40, ops));
        check("offset past", 5, LineIndex.lineOf(ends, 261, ops));
        check("offset empty", 0, LineIndex.lineOf(new long[0], 1, ops));

        check("brackets", false, Brackets.balanced("if (a[i] > b) { x = (y]; }"));
        check("brackets ok", true, Brackets.balanced("{[()]}"));
        check("brackets empty", true, Brackets.balanced(""));
        check("brackets closer", "[0]", s(Brackets.unmatched(")")));
        check("brackets recovery", "[20, 22]", s(Brackets.unmatched("if (a[i] > b) { x = (y]; }")));
        check("brackets deque", false, Brackets.balancedDeque("(y]"));
        check("brackets deque ok", true, Brackets.balancedDeque("{[()]}"));

        Document d = new Document("a b a\nc\n\nd e\n");
        check("doc paragraphs", "[4, 2]", s(d.paragraphs));
        check("doc ends", "[6, 8, 9, 13]", Arrays.toString(d.lineEnds));
        check("doc empty", "[]", s(new Document("").paragraphs));

        measure();
        System.out.println("\nPassed " + passed + ", failed " + failed);
        return failed == 0;
    }

    /** Doubling experiment: brute-force vs efficient operation counts. */
    private static void measure() {
        System.out.println("n | sums brute/fast | find brute/KMP | line brute/binary");
        for (int n = 1000; n <= 8000; n *= 2) {
            Generator g = new Generator(42);
            int[] words = new int[n];
            long[] ends = new long[n];
            for (int i = 0; i < n; i++) {
                words[i] = g.next(300);
                ends[i] = (i == 0 ? 0 : ends[i - 1]) + 1 + g.next(80);
            }
            long[] sumF = new long[1];
            long[] p = ParagraphCounts.prefix(words, sumF);   // counts the build
            long[] sumB = new long[1], findB = new long[1], findF = new long[1], lineB = new long[1], lineF = new long[1];
            for (int q = 0; q < n; q++) {   // n random queries
                int a = g.next(n), b = g.next(n), l = Math.min(a, b), r = Math.max(a, b);
                check("sum agrees", ParagraphCounts.bruteQuery(words, l, r, sumB), ParagraphCounts.query(p, l, r, sumF));
                long high = g.next(32768), low = g.next(32768);   // next() gives 15 bits at most
                long k = 1 + (high * 32768 + low) % ends[n - 1]; // offset anywhere in the file
                check("line agrees", LineIndex.bruteLineOf(ends, k, lineB), LineIndex.lineOf(ends, k, lineF));
            }
            String text = "a".repeat(n), term = "a".repeat(50) + "b";   // worst case for brute force
            check("find agrees", TextSearch.bruteCount(text, term, findB), TextSearch.count(text, term, findF));
            System.out.println(n + " | " + sumB[0] + "/" + sumF[0] + " | " + findB[0] + "/" + findF[0]
                    + " | " + lineB[0] + "/" + lineF[0]);
        }
    }
}
