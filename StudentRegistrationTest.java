import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class StudentRegistrationTest {
    private static int passed = 0;

    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
        passed++;
        System.out.println("PASS: " + description);
    }

    private static String displayOutput() {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer));
            StudentRegistration.display();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }

    public static void main(String[] args) {
        check(displayOutput().contains("No students registered."), "Empty list");
        check(!StudentRegistration.add("", 20, 85), "Empty name rejected");
        check(!StudentRegistration.add("   ", 20, 85), "Blank name rejected");
        check(!StudentRegistration.add(null, 20, 85), "Null name rejected");
        check(!StudentRegistration.add("Ana", -5, 85), "Negative age rejected");
        check(!StudentRegistration.add("Ana", 0, 85), "Zero age rejected");
        check(!StudentRegistration.add("Ana", 20, -1), "Negative grade rejected");
        check(!StudentRegistration.add("Ana", 20, 150), "Grade above 100 rejected");
        check(!StudentRegistration.add("Ana", 20, Double.NaN), "NaN grade rejected");
        check(!StudentRegistration.add("Ana", 20, Double.POSITIVE_INFINITY), "Infinite grade rejected");
        check(displayOutput().contains("No students registered."), "Invalid records not stored");
        check(StudentRegistration.add("John", 20, 85), "Valid registration accepted");
        check(!StudentRegistration.add("John", 20, 85), "Duplicate rejected");
        check(!StudentRegistration.add(" john ", 21, 90), "Case and whitespace duplicate rejected");
        check(StudentRegistration.add(" Ana ", 19, 0), "Minimum grade accepted");
        check(StudentRegistration.add("Maria", 21, 100), "Maximum grade accepted");
        String output = displayOutput();
        check(output.contains("Name: John | Age: 20 | Grade: 85.0"), "Complete student details displayed");
        check(output.contains("Name: Ana | Age: 19 | Grade: 0.0"), "Name normalized and stored");
        check(output.contains("Name: Maria | Age: 21 | Grade: 100.0"), "Multiple students displayed");
        check(output.split("Name: ", -1).length - 1 == 3, "Only three valid students stored");
        System.out.println("All " + passed + " tests passed.");
    }
}
