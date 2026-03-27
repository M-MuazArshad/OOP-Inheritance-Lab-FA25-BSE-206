public class GraduateStudent extends Student {

    private String thesisTitle;
    private String researchArea;

    public GraduateStudent(String name, int age, String gender,
                           String regNo, String program, int semester,
                           String thesisTitle, String researchArea) {
        super(name, age, gender, regNo, program, semester);
        this.thesisTitle = thesisTitle;
        this.researchArea = researchArea;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Research Area: " + researchArea);
    }

    public void submitThesis() {
        System.out.println("Submitting thesis titled: " + thesisTitle + " in " + researchArea);
    }

    @Override
    public double calculateFee() {
        double totalFee = super.calculateFee() + 500; // Extra fee for graduate program
        return totalFee;
    }

    @Override
    public String toString() {
        return String.format("%s, Thesis=%s, Research=%s",
                super.toString(), thesisTitle, researchArea);
    }
}