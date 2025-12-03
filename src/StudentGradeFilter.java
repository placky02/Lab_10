import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StudentGradeFilter {

    private String inputFile;
    private String outputFile;

    public StudentGradeFilter(String inputFile, String outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
    }

    public void filterStudentsWithGrade5() throws IOException {
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;

        try {
            // Create reader and writer using Character-Based Streams
            fileReader = new FileReader(inputFile);
            bufferedReader = new BufferedReader(fileReader);
            fileWriter = new FileWriter(outputFile);
            bufferedWriter = new BufferedWriter(fileWriter);

            System.out.println("Reading file: " + inputFile);
            System.out.println("Filtering students with grade 5...\n");

            String line;
            int count = 0;

            while ((line = bufferedReader.readLine()) != null) {
                // Check if line contains grade 5
                if (!line.trim().isEmpty()) {
                    String[] parts = line.split("\\s+");

                    // Check if any part is exactly "5"
                    boolean hasGrade5 = false;
                    for (String part : parts) {
                        if (part.equals("5")) {
                            hasGrade5 = true;
                            break;
                        }
                    }

                    if (hasGrade5) {
                        bufferedWriter.write(line);
                        bufferedWriter.newLine();
                        System.out.println("Found: " + line);
                        count++;
                    }
                }
            }

            System.out.println("\n=== Summary ===");
            System.out.println("Total students with grade 5: " + count);
            System.out.println("Results saved to: " + outputFile);

        } finally {
            // Manually close resources in reverse order
            if (bufferedWriter != null) {
                try {
                    bufferedWriter.close();
                } catch (IOException e) {
                    System.err.println("Error closing BufferedWriter: " + e.getMessage());
                }
            }
            if (fileWriter != null) {
                try {
                    fileWriter.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileWriter: " + e.getMessage());
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    System.err.println("Error closing BufferedReader: " + e.getMessage());
                }
            }
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileReader: " + e.getMessage());
                }
            }
        }
    }
}
