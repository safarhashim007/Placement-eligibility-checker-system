// Main.java
import java.util.Scanner;

public class Main {
    private static Scanner         sc      = new Scanner(System.in);
    private static PlacementChecker checker = new PlacementChecker();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    PLACEMENT ELIGIBILITY CHECKER     ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addStudentFlow();
                case 2 -> checker.viewAllStudents();
                case 3 -> checkEligibilityFlow();
                case 4 -> checker.viewEligibleStudents();
                case 5 -> checker.saveToFile();
                case 6 -> checker.loadFromFile();
                case 7 -> { System.out.println("Goodbye!"); running = false; }
                default -> System.out.println("Invalid option.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n┌──────────────────────────────────┐");
        System.out.println("│            MAIN MENU             │");
        System.out.println("├──────────────────────────────────┤");
        System.out.println("│  1. Add Student Record           │");
        System.out.println("│  2. View All Students            │");
        System.out.println("│  3. Check Eligibility            │");
        System.out.println("│  4. View Eligible Students       │");
        System.out.println("│  5. Save Records to File         │");
        System.out.println("│  6. Load Records from File       │");
        System.out.println("│  7. Exit                         │");
        System.out.println("└──────────────────────────────────┘");
    }

    private static void addStudentFlow() {
        System.out.print("\n  Student ID   : ");
        String id = sc.nextLine().trim();

        System.out.print("  Name         : ");
        String name = sc.nextLine().trim();

        System.out.print("  Department   : ");
        String dept = sc.nextLine().trim();

        double cgpa = readDouble("  CGPA (0-10)  : ");
        while (cgpa < 0 || cgpa > 10) {
            System.out.println("  ⚠ CGPA must be between 0 and 10.");
            cgpa = readDouble("  CGPA (0-10)  : ");
        }

        int arrears = readInt("  Arrears      : ");
        while (arrears < 0) {
            System.out.println("  ⚠ Arrears cannot be negative.");
            arrears = readInt("  Arrears      : ");
        }

        int skill = readInt("  Skill (0-100): ");
        while (skill < 0 || skill > 100) {
            System.out.println("  ⚠ Skill score must be between 0 and 100.");
            skill = readInt("  Skill (0-100): ");
        }

        checker.addStudent(id, name, dept, cgpa, arrears, skill);
    }

    private static void checkEligibilityFlow() {
        System.out.println("\n  Enter Eligibility Criteria:");
        double minCGPA   = readDouble("  Min CGPA     : ");
        int    maxArrears = readInt  ("  Max Arrears  : ");
        int    minSkill   = readInt  ("  Min Skill    : ");
        checker.checkEligibility(minCGPA, maxArrears, minSkill);
    }

    // ─── Safe input readers ───────────────────────────────────────
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) {
                System.out.println("  ⚠ Enter a valid integer."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) {
                System.out.println("  ⚠ Enter a valid number."); }
        }
    }
}