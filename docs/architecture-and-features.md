**Architecture and Features**

This overview is based on application classes recovered from the compiled APK using JADX.

**Screen flow**

```text
MainActivity
    ↓ select category
QuizActivity ← Firebase Realtime Database
    ↓ quiz complete
ScoreActivity
    ↓ replay or home
```

**Main screens**
- **MainActivity:** daily Bible quote, image carousel, and category grid.
- **QuizActivity:** retrieves questions by category; there are ten questions, four options, random selection, a timer, answer feedback, and score tracking.
- **ScoreActivity:** displays the score and elapsed time, with replay and home navigation.

**Question data**

The question model includes `question`, `option1`–`option4`, `answer`, and `category`.

The code references this Firebase Realtime Database structure:

```text
questions/
  <category>/
    <question-records>
```

The score calculation awards 20 points per correct answer.

**Recovery note**
JADX emitted Java-like files from Kotlin-originated bytecode. These are decompiled representations, not the original Kotlin source. See [recovery notes](recovery-notes.md).
