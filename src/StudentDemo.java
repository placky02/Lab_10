import java.io.IOException;
public class StudentDemo {
    public static void main(String[] args) {
        String inputFile = "studentsGroup4.txt";
        String outputFile = "students_grade5.txt";

        StudentGradeFilter filter = new StudentGradeFilter(inputFile, outputFile);

        try {
            filter.filterStudentsWithGrade5();
        } catch (IOException e) {
            System.err.println("An error occurred while processing the file:");
            System.err.println("Error message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
