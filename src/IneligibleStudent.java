// IneligibleStudent.java
public class IneligibleStudent extends Student {

    public IneligibleStudent(String studentId, String name, String department,
                             double cgpa, int arrearsCount, int skillScore) {
        super(studentId, name, department, cgpa, arrearsCount, skillScore);
    }

    @Override
    public String getStatus() {
        return "NOT ELIGIBLE";
    }

    @Override
    public boolean isEligible(double minCGPA, int maxArrears, int minSkill) {
        return false; // already marked ineligible
    }
}