public class Demo{

    public static void main(String[] args) {

        System.out.println("----- Person -----");
        Person p1 = new Person("Hassan", 20, "Male");
        p1.displayInfo();
        System.out.println("Fee: " + p1.calculateFee());
        System.out.println(p1);

        System.out.println("\n----- Student -----");
        Student s1 = new Student("Ali", 22, "Male", "FA25-BSE-206", "Computer Science", 4);
        s1.displayInfo();
        s1.study();
        System.out.println("Fee: " + s1.calculateFee());
        System.out.println(s1);

        System.out.println("\n----- Graduate Student -----");
        GraduateStudent g1 = new GraduateStudent("Ahmed", 24, "Male", "FA25-BSE-206-G", "Computer Science", 6,
                "AI in Healthcare", "Artificial Intelligence");
        g1.displayInfo();
        g1.study();
        g1.submitThesis();
        System.out.println("Fee: " + g1.calculateFee());
        System.out.println(g1);
    }
}