# Placement Eligibility Checker System

A Java-based console application designed to evaluate and manage student placement eligibility based on customizable academic criteria. 

## Features

- **Add Student Records:** Register students with their ID, Name, Department, CGPA, Arrears, and Skill score.
- **View All Students:** Display a tabular list of all registered students and their current eligibility status.
- **Check Eligibility:** Dynamically filter students based on custom criteria (Minimum CGPA, Maximum Arrears, Minimum Skill Score).
- **View Eligible Students:** Display only the students who met the latest eligibility check criteria.
- **File Persistence:** 
  - Save all student records to `students.txt`.
  - Load existing records from `students.txt`.
  - Automatically exports eligible students to `eligible.txt` in the background after an eligibility check.

## Project Structure

- `src/Main.java`: The entry point containing the interactive console menu.
- `src/PlacementChecker.java`: Core logic for managing students, checking eligibility, and file I/O operations.
- `src/Student.java`: The base abstract or parent class representing a student.
- `src/EligibleStudent.java`: Represents a student who meets the placement criteria.
- `src/IneligibleStudent.java`: Represents a student who hasn't met or been evaluated for the placement criteria yet.

## Prerequisites

- Java Development Kit (JDK) 11 or higher.

## How to Run

1. **Compile the code:**
   Navigate to the `src` directory and compile the Java files.
   ```bash
   cd src
   javac *.java
   ```

2. **Run the application:**
   Execute the `Main` class.
   ```bash
   java Main
   ```

## Usage Instructions

1. Upon running the application, you will be greeted with a Main Menu.
2. Choose **Option 1** to input student details. Make sure to provide valid data (e.g., CGPA between 0 and 10).
3. Use **Option 5** to save your entered records to `students.txt` so they aren't lost when the application closes.
4. Next time you run the app, choose **Option 6** to load the previously saved students.
5. Select **Option 3** to perform an eligibility check by entering the minimum standards for your placement drive.
6. Check **Option 4** to see the resulting shortlist of eligible students.

## License

This project is open-source and available for educational and personal use.
