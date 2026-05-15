// EligibleStudent.java
public class EligibleStudent extends Student {

    public EligibleStudent(String studentId, String name, String department,
                           double cgpa, int arrearsCount, int skillScore) {
        super(studentId, name, department, cgpa, arrearsCount, skillScore);
    }

    @Override
    public String getStatus() {
        return "ELIGIBLE";
    }

    @Override
    public boolean isEligible(double minCGPA, int maxArrears, int minSkill) {
        return cgpa >= minCGPA &&
                arrearsCount <= maxArrears &&
                skillScore >= minSkill;
    }
}