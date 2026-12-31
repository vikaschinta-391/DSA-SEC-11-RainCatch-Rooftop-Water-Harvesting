# RainCatch — M3/M4 reference branch

**This branch contains an AI-assisted learning example and diagnostic tests, not a student-authored milestone submission.** Keep the main branch and individual contributions separate; learners should explain, adapt or independently implement, test, and cite any assistance under their course rules.

The existing integrated Java program is unchanged. The separate comparison class demonstrates direct scan vs prefix sums for M3 and repeated boundary scans vs two pointers for M4.

## Run with a JDK
```sh
javac -d out RainCatchProject.java review-reference/RainCatchComparison.java
java -ea -cp out RainCatchProject test
java -ea -cp out RainCatchComparison
```

## Verified outputs
See [reference notes](review-reference/NOTES.md). The comparison tests ran against the original main source on Java 21. None of these tests establishes the team's submission status. The code and notes in this branch are for review and learning; don't label this branch as a completed individual milestone or count the AI-assisted commit as personal work.

The project still needs its real team-authored module files, documentation and checkpoint tags. This branch does not change main, permissions or tags.
