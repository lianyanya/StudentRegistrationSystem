import java.util.ArrayList;

public class StudentRegistration {
    private static final ArrayList<Student> students = new ArrayList<>();

    private static class Student {
        private final String name;
        private final int age;
        private final double grade;

        Student(String name, int age, double grade) {
            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return "Name: " + name + " | Age: " + age + " | Grade: " + grade;
        }
    }

    public static boolean add(String name, int age, double grade) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid name: name is required.");
            return false;
        }
        name = name.trim();
        if (age <= 0) {
            System.out.println("Invalid age: age must be positive.");
            return false;
        }
        if (!Double.isFinite(grade) || grade < 0 || grade > 100) {
            System.out.println("Invalid grade: grade must be between 0 and 100.");
            return false;
        }
        for (Student student : students) {
            if (student.name.equalsIgnoreCase(name)) {
                System.out.println("Duplicate student: " + name);
                return false;
            }
        }
        Student student = new Student(name, age, grade);
        students.add(student);
        System.out.println("Student Added!");
        System.out.println(student);
        return true;
    }

    public static void display() {
        System.out.println("\nRegistered Students:");
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public static void main(String[] args) {
        add("", -5, 150);
        add("John", 20, 85);
        add("John", 20, 85);
        display();
    }
}
