# Piano Trainer

A simple Java command-line flashcard tool designed to help beginners practice reading piano sheet music, test note recognition, and track scores.

## The Problem

Beginners learning to read piano sheet music often struggle to build speed and accuracy when identifying musical notes and connecting them to keys on the keyboard. Practicing without structured flashcards or score tracking makes it harder to notice recurring mistakes and stay consistent.

## How it works

Piano Trainer presents piano note flashcards in the command line, checks the user's answer, tracks streaks and scores, and saves practice progress to `scores.txt`.

System Diagram: (https://drive.google.com/file/d/16RsYnGA-rPYaywxqsWmP3Crey0XEmdx6/view?usp=sharing)

## MVP Scope

- Random Note Generator
- An interface that displays note and wait for user to type answer.
- Answer Checker and Score Tracker


## Tech Stack

- **Language:** Java
- **Libraries/Tools:** Standard Java libraries only (`java.util.Scanner`, `java.util.Random`, `java.io`, `java.awt`, `javax.swing`)
- **Data Storage:** Plain text file (`scores.txt`) for high scores and practice progress
- **Data Sources:** None
## Setup Requirements
- Java Development Kit (JDK) 11 or newer. Check with java -version and javac -version.
- Git
## Steps
### Clone the repository:
```bash
git clone https://github.com/mimikittybbi/piano-trainer.git
cd piano-trainer
```
### Compile the source files:
```bash
mkdir -p out
javac -d out src/*.java
```
### Run the program:
```bash
java -cp out Main
```
Type the name of the note shown (for example C), then press Enter. Type quit to end the session.
### Example Session
```
Welcome to Piano Trainer!
Type the name of each note. Type "quit" to stop.
You have 10.0 seconds per note.
No screen found, so notes will be shown as text.

Note: C4
Your answer: C
Correct! Streak: 1 | Score: 1 | Time: 2.31s

Note: F#3
Your answer: G
Incorrect. The answer was F#. Streak: 0 | Score: 1

Note: A4
Your answer: quit

Final score: 1 | Best streak: 1 | Average time: 2.31s
New high score saved to scores.txt
```
## Roadmap
- [x] Set up the Git repository and Java project structure
- [x] Create the Note class to represent musical notes (name and octave)
- [x] Build a random note generator
- [x] Implement the terminal prompt to display the note and read user input
- [x] Add scoring logic to check answers and track correct/incorrect streaks
- [x] Record high scores to a text file
- [x] Time each answer to measure reading speed
- [x] Show average response time alongside the high score
## Demo
Video walkthrough
(https://canva.link/w93205qj2bt1dvt)
