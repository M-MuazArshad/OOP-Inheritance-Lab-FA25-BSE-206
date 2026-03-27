public class Person {

    private String name;
    private int age;
    private String gender;

    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }

    public double calculateFee() {
        // For base person, fee is 0
        return 0;
    }

    @Override
    public String toString() {
        return String.format("Person[Name=%s, Age=%d, Gender=%s]", name, age, gender);
    }
}
