# Student Grade Tracker (Java)

A console-based Java application for managing student grades using `ArrayList`.

## Features
- Add students.
- Add multiple grades for each student.
- View an individual student's grades, average, highest, and lowest score.
- Display a class summary report.
- Validate grade input (0 to 100) and handle invalid menu input.

## Requirements
- Java JDK 14 or later (the program uses switch expressions with arrow labels).
- A terminal or command prompt.

## How to run

1. Open a terminal in the project folder.
2. Compile:

   ```bash
   javac StudentGradeTracker.java
   ```

3. Run:

   ```bash
   java StudentGradeTracker
   ```

## Notes
- Data is stored in memory while the program is running. It is cleared when the application exits.
- The class average is calculated across all grade entries, not by averaging each student's average.

