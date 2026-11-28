
import java.util.ArrayList;

public class StudentRegistration {

    private static ArrayList<Student> students = new ArrayList<>();

    // Student record
    static class Student {
        private String name;
        private int age;
        private double grade;

        public Student(String name, int age, double grade) {
            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public double getGrade() {
            return grade;
        }
    }

    // Add a student with input validation
    public static boolean add(String n, int a, double g) {

        // Check for null or empty name
        if (n == null || n.trim().isEmpty()) {
            System.out.println("Invalid name.");
            return false;
        }

        // Check age
        if (a <= 0) {
            System.out.println("Invalid age.");
            return false;
        }

        // Check grade
        if (Double.isNaN(g) || Double.isInfinite(g)
                || g < 0 || g > 100) {
            System.out.println("Invalid grade.");
            return false;
        }

        String cleanedName = n.trim();

        // Check for duplicate names
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(cleanedName)) {
                System.out.println("Student already exists.");
                return false;
            }
        }

        // Add valid student
        students.add(new Student(cleanedName, a, g));

        System.out.println("Student Added!");
        System.out.println("Name: " + cleanedName);
        System.out.println("Age: " + a);
        System.out.println("Grade: " + g);

        return true;
    }

    // Display all registered students
    public static void display() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            System.out.println(
                "Name: " + student.getName()
                + " | Age: " + student.getAge()
                + " | Grade: " + student.getGrade()
            );
        }
    }

    public static void main(String[] args) {

        add("", -5, 150);
        add("John", 20, 85);
        add("John", 20, 85);

        display();
    }
}
