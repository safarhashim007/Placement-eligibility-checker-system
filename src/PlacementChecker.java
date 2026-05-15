// PlacementChecker.java
import java.io.*;
import java.util.*;

public class PlacementChecker {
    private ArrayList<Student> studentList  = new ArrayList<>();
    private ArrayList<Student> eligibleList = new ArrayList<>();

    private static final String STUDENT_FILE  = "students.txt";
    private static final String ELIGIBLE_FILE = "eligible.txt";

    // ─── ADD STUDENT ─────────────────────────────────────────────
    public void addStudent(String id, String name, String dept,
                           double cgpa, int arrears, int skill) {
        // Default: add as IneligibleStudent until filtered
        Student s = new IneligibleStudent(id, name, dept,
                cgpa, arrears, skill);
        studentList.add(s);
        System.out.println("✔ Student added: " + name);
    }

    // ─── VIEW ALL STUDENTS ───────────────────────────────────────
    public void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("  No student records found.");
            return;
        }
        printHeader();
        for (Student s : studentList) s.display();
        System.out.println("  Total: " + studentList.size() + " student(s).");
    }

    // ─── CHECK ELIGIBILITY ───────────────────────────────────────
    public void checkEligibility(double minCGPA,
                                 int maxArrears, int minSkill) {
        eligibleList.clear();

        System.out.println("\n  Filtering with criteria:");
        System.out.println("  Min CGPA     : " + minCGPA);
        System.out.println("  Max Arrears  : " + maxArrears);
        System.out.println("  Min Skill    : " + minSkill);
        System.out.println();

        for (Student s : studentList) {
            if (s.getCgpa()         >= minCGPA  &&
                    s.getArrearsCount() <= maxArrears &&
                    s.getSkillScore()   >= minSkill) {

                // Promote to EligibleStudent
                EligibleStudent es = new EligibleStudent(
                        s.getStudentId(), s.getName(), s.getDepartment(),
                        s.getCgpa(), s.getArrearsCount(), s.getSkillScore());
                eligibleList.add(es);
            }
        }

        System.out.println("  ✔ Eligible   : " + eligibleList.size());
        System.out.println("  ✗ Ineligible : " +
                (studentList.size() - eligibleList.size()));

        // Save eligible list to file in a separate thread
        new Thread(() -> saveEligibleToFile()).start();
    }

    // ─── VIEW ELIGIBLE STUDENTS ──────────────────────────────────
    public void viewEligibleStudents() {
        if (eligibleList.isEmpty()) {
            System.out.println("  No eligible students yet." +
                    " Run eligibility check first.");
            return;
        }
        printHeader();
        for (Student s : eligibleList) s.display();
        System.out.println("  Total Eligible: " + eligibleList.size());
    }

    // ─── FILE HANDLING ───────────────────────────────────────────

    public void saveToFile() {
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter(STUDENT_FILE))) {
            for (Student s : studentList) pw.println(s.toFileString());
            System.out.println("✔ Records saved to " + STUDENT_FILE);
        } catch (IOException e) {
            System.out.println("⚠ Save failed: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File f = new File(STUDENT_FILE);
        if (!f.exists()) {
            System.out.println("⚠ No saved file found.");
            return;
        }
        studentList.clear();
        try (BufferedReader br =
                     new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                // p: id, name, dept, cgpa, arrears, skill
                studentList.add(new IneligibleStudent(
                        p[0], p[1], p[2],
                        Double.parseDouble(p[3]),
                        Integer.parseInt(p[4]),
                        Integer.parseInt(p[5])));
            }
            System.out.println("✔ Loaded " + studentList.size()
                    + " record(s) from file.");
        } catch (IOException e) {
            System.out.println("⚠ Load failed: " + e.getMessage());
        }
    }

    private void saveEligibleToFile() {
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter(ELIGIBLE_FILE))) {
            for (Student s : eligibleList) pw.println(s.toFileString());
            System.out.println("✔ Eligible list saved to "
                    + ELIGIBLE_FILE);
        } catch (IOException e) {
            System.out.println("⚠ Could not save eligible list.");
        }
    }

    // ─── HELPER ──────────────────────────────────────────────────
    private void printHeader() {
        System.out.println();
        System.out.printf("%-10s %-15s %-10s %-6s %-8s %-10s %-12s%n",
                "ID", "Name", "Dept", "CGPA", "Arrears", "Skill", "Status");
        System.out.println("-".repeat(75));
    }
}