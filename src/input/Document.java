package input;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Turns a text file into the data each feature needs. */
public final class Document {
    public final String text;
    public final String[] words;   // words[id] = the word
    public final int[] wordIds;    // the text as ids
    public final int[] paragraphs; // word count per paragraph
    public final long[] lineEnds;  // cumulative line ends

    public Document(String raw) {
        text = raw.replace("\r\n", "\n");
        Map<String, Integer> ids = new LinkedHashMap<>();
        List<Integer> seq = new ArrayList<>();
        for (String w : split(text)) seq.add(ids.computeIfAbsent(w, k -> ids.size()));
        words = ids.keySet().toArray(new String[0]);
        wordIds = seq.stream().mapToInt(Integer::intValue).toArray();
        paragraphs = text.isBlank() ? new int[0]
                : java.util.Arrays.stream(text.strip().split("\n\\s*\n")).mapToInt(p -> split(p).size()).toArray();
        List<Long> ends = new ArrayList<>();
        for (int i = 0; i < text.length(); i++)
            if (text.charAt(i) == '\n' || i == text.length() - 1) ends.add(i + 1L);
        lineEnds = ends.stream().mapToLong(Long::longValue).toArray();
    }

    public static Document open(String path) throws IOException {
        return new Document(Files.readString(Path.of(path), StandardCharsets.UTF_8));
    }

    private static List<String> split(String s) {
        List<String> out = new ArrayList<>();
        for (String w : s.toLowerCase().split("[^\\p{L}\\p{N}']+")) if (!w.isEmpty()) out.add(w);
        return out;
    }
}
