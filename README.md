# Piano Trainer

A simple Java command-line flashcard tool designed to help beginners practice reading piano sheet music, test note recognition, and track scores.

## The Problem

Beginners learning to read piano sheet music often struggle to build speed and accuracy when identifying musical notes and connecting them to keys on the keyboard. Practicing without structured flashcards or score tracking makes it harder to notice recurring mistakes and stay consistent.

## Diagram

Piano Trainer presents piano note flashcards in the command line, checks the user's answer, tracks streaks and scores, and saves practice progress to `scores.txt`.

![System Diagram]((https://drive.google.com/file/d/16RsYnGA-rPYaywxqsWmP3Crey0XEmdx6/view?usp=sharing))

## MVP Scope

- Random Note Generator
- An interface that displays note and wait for user to type answer.
- Answer Checker and Score Tracker


## Tech Stack

- **Language:** Java
- **Libraries/Tools:** Standard Java libraries (`java.util.Scanner`, `java.util.Random`, `java.io.*`)
- **Data Storage:** A simple plain text file (`scores.txt`) to save high scores or practice progress
- **Data Sources:** None (or maybe some sheet music on Musescore)
