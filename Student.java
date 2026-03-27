public class Student extends Person {

    private String regNo;
    private String program;
    private int semester;

    public Student(String name, int age, String gender,
                   String regNo, String program, int semester) {
        super(name, age, gender);
        this.regNo = regNo;
        this.program = program;
        this.semester = semester;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Reg No: " + regNo);
        System.out.println("Program: " + program);
        System.out.println("Semester: " + semester);
    }

    public void study() {
        System.out.println("Student " + regNo + " is studying in " + program + " semester " + semester);
    }

    @Override
    public double calculateFee() {
        // Example: tuition fee per semester
        double fee = semester * 1500;
        return fee;
    }

    @Override
    public String toString() {
        return String.format("%s, RegNo=%s, Program=%s, Semester=%d",
                super.toString(), regNo, program, semester);
    }
}