<div align="center">

# 📝 Note-nest

**Text Editor Core** — word counts, find, autocorrect & bracket matching as data-structure exercises.

[![Java](https://img.shields.io/badge/Java-11%20(source)%20·%2021%20(runtime)-ED8B00?logo=java&logoColor=white)]()
[![Milestones](https://img.shields.io/badge/milestones-6_/_6-brightgreen)]()

</div>

---

## 📐 Overview

| | |
|:--|:--|
| **Domain** | Productivity |
| **Scope** | Team of 3 · 6 milestones · 12 weeks |
| **Weeks** | W1 · W4 · W5 · W7 · W8 · W12 |
| **Concepts** | hashing · DP · prefix sums · KMP · binary search · stack |

Documents modeled as strings. Synthetic data via LCG for cross-language reproducibility.

---

## 🧩 Milestones

| Wk | Name | Technique | Complexity |
|:--:|:-----|:----------|:----------:|
| 1 | Most used word | Hashing / counting | `O(n)` |
| 4 | Autocorrect distance | Memoisation / DP | `O(nm)` |
| 5 | Words in paragraphs | Prefix sums | `O(n + q)` |
| 7 | Find all | KMP | `O(n + m)` |
| 8 | Jump to offset | Binary search | `O(log n)` |
| 12 | Bracket matching | Stack | `O(n)` |

### Worked Examples

1 [7,3,7,1,3,7,2] → most frequent=7 (count 3), distinct=4
2 "algoritm" vs "algorithm" → 1
3 [120,85,240,60,175] q:[1,3] → [385, 680]
4 "abracadabra abracadabra" → 4
5 [40,95,130,180,260] k=140 → 3
6 "if (a[i] > b) { x = (y]; }" → false

---

## 🚀 Build & Run

```bash
# compile (Java 11 source level, runs on JDK 11+)
javac --release 11 -d out $(find src test -name '*.java')

# run (JDK 11, 17, 21, 25 — any modern JVM works)
java -cp out NoteNest       # app
java -cp out TestSuite      # tests

# package
jar cf note-nest.jar -C out .
```

## 📁 Structure

```
src/
├── NoteNest.java             # entry point
├── core/
│   ├── WordStats.java        # W1  · hashing
│   ├── EditDistance.java     # W4  · DP
│   ├── ParagraphCounts.java  # W5  · prefix sums
│   ├── TextSearch.java       # W7  · KMP
│   ├── LineIndex.java        # W8  · binary search
│   └── Brackets.java         # W12 · stack
└── input/
    ├── Document.java
    └── Generator.java        # LCG
test/
└── TestSuite.java
```

## ⚠️ Limitations

"Jump to offset" counts Java `char`s, so one emoji counts as two positions.
