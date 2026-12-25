import core.*;
import input.Document;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

/** Menu: open a file, choose a feature, validate, run, show, repeat. */
public final class NoteNest {
    private static final Scanner IN = new Scanner(System.in);
    private static Document doc;

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("test")) {
            System.exit(TestSuite.run() ? 0 : 1);
        }
        open();
        while (doc != null) {
            System.out.println("\n1 Top word  2 Autocorrect  3 Paragraph words  4 Find all"
                    + "\n5 Jump to offset  6 Brackets  7 Open another file  0 Exit");
            String choice = ask("Choose: ");
            if (choice == null || choice.strip().equals("0")) return;
            run(choice);
        }
    }

    /** Returns null when input ends. */
    private static String ask(String prompt) {
        System.out.print(prompt);
        return IN.hasNextLine() ? IN.nextLine() : null;
    }

    /** Keeps asking until a file opens; a blank line cancels. */
    private static void open() {
        while (true) {
            String path = ask("File to open (blank to cancel): ");
            if (path == null || path.isBlank()) return;
            try {
                doc = Document.open(path.strip());
                return;
            } catch (IOException | java.nio.file.InvalidPathException e) {
                System.out.println("Cannot open that file as UTF-8 text.");
            }
        }
    }

    /** A number in 1..max, or -1 if invalid. */
    private static long number(String prompt, long max) {
        String s = ask(prompt + " (1-" + max + "): ");
        try {
            long n = Long.parseLong(s == null ? "" : s.strip());
            if (n >= 1 && n <= max) return n;
        } catch (NumberFormatException ignored) { }
        System.out.println("Invalid number.");
        return -1;
    }

    private static void run(String choice) {
        switch (choice.strip()) {
            case "1": {
                int[] r = WordStats.top(doc.wordIds);
                System.out.println(r[0] < 0 ? "No words." :
                        "most frequent=" + doc.words[r[0]] + " (count " + r[1] + "), distinct=" + r[2]);
                break;
            }
            case "2": {
                String a = ask("Word: "), b = ask("Suggestion: ");
                if (a != null && b != null) System.out.println("Edit distance: " + EditDistance.distance(a, b));
                break;
            }
            case "3": {
                int n = doc.paragraphs.length;
                if (n == 0) { System.out.println("No paragraphs."); break; }
                long l = number("First paragraph", n);
                if (l < 0) break;
                long r = number("Last paragraph", n);
                if (r < 0) break;
                if (r < l) { System.out.println("Last is before first."); break; }
                long[] p = ParagraphCounts.prefix(doc.paragraphs);
                System.out.println("Words: " + ParagraphCounts.query(p, (int) l - 1, (int) r - 1));
                break;
            }
            case "4": {
                String term = ask("Search term (case-sensitive): ");
                if (term == null || term.isEmpty()) System.out.println("Empty term.");
                else System.out.println("Matches: " + TextSearch.count(doc.text, term, new long[1]));
                break;
            }
            case "5": {
                if (doc.text.isEmpty()) { System.out.println("File is empty."); break; }
                long k = number("Character position", doc.text.length());
                if (k > 0) System.out.println("Line " + (LineIndex.lineOf(doc.lineEnds, k, new long[1]) + 1));
                break;
            }
            case "6": {
                int[] bad = Brackets.unmatched(doc.text);
                System.out.println(bad.length == 0 ? "All brackets match."
                        : "Unmatched at positions (from 0): " + Arrays.toString(bad));
                break;
            }
            case "7": open(); break;
            default: System.out.println("Unknown choice.");
        }
    }
}
