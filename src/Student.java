// Student.java
public abstract class Student {
    protected String studentId;
    protected String name;
    protected String department;
    protected double cgpa;
    protected int    arrearsCount;
    protected int    skillScore;

    public Student(String studentId, String name, String department,
                   double cgpa, int arrearsCount, int skillScore) {
        this.studentId    = studentId;
        this.name         = name;
        this.department   = department;
        this.cgpa         = cgpa;
        this.arrearsCount = arrearsCount;
        this.skillScore   = skillScore;
    }

    // Abstract method — subclass decides eligibility label
    public abstract String getStatus();

    // Abstract method — subclass defines eligibility logic
    public abstract boolean isEligible(double minCGPA,
                                       int maxArrears,
                                       int minSkill);

    // Common display method
    public void display() {
        System.out.printf("%-10s %-15s %-10s %-6.2f %-8d %-10d %-12s%n",
                studentId, name, department,
                cgpa, arrearsCount, skillScore, getStatus());
    }

    // For saving to file
    public String toFileString() {
        return studentId + "," + name + "," + department + "," +
                cgpa + "," + arrearsCount + "," + skillScore;
    }

    // Getters
    public String getStudentId()   { return studentId; }
    public String getName()        { return name; }
    public String getDepartment()  { return department; }
    public double getCgpa()        { return cgpa; }
    public int    getArrearsCount(){ return arrearsCount; }
    public int    getSkillScore()  { return skillScore; }
}