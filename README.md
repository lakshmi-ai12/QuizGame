# Java Quiz Game

A simple console-based quiz game written in Java.

## Features
- 12 multiple-choice questions
- Questions and options are shuffled every round
- 15-second time limit per question (late answers score no mark)
- High score saved to `highscore.txt`
- Option to play again

## Requirements
- JDK 11 or later

## How to Run
```bash
javac QuizGame.java
java QuizGame
```

## How to Play
Type 1, 2, 3 or 4 and press Enter.

## Add Your Own Questions
Add a line to the `QUESTIONS` array in `QuizGame.java`.
The first item is the question, then the correct answer, then three wrong answers.

```java
{"Your question?", "Correct", "Wrong 1", "Wrong 2", "Wrong 3"},
```
