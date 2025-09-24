import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FeedbackLogger {
    private Scanner scanner;

    public FeedbackLogger() {
        scanner = new Scanner(System.in);
    }

    // Capture a single problem
    public String getSingleProblem() {
        String input;
        while (true) {
            System.out.print("Enter the problem: ");
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Problem cannot be empty. Try again.");
            } else {
                return input;
            }
        }
    }

    // Capture multiple problems
    public List<String> getMultipleProblems() {
        List<String> problems = new ArrayList<>();
        System.out.println("Enter problems (type 'exit' to stop):");
        while (true) {
            String problem = scanner.nextLine().trim();
            if (problem.equalsIgnoreCase("exit")) {
                System.out.println(" Problem entry stopped.");
                break;
            }
            if (problem.isEmpty()) {
                System.out.println(" Empty problem not allowed. Try again.");
                continue;
            }
            problems.add(problem);
            System.out.println(" Problem recorded: " + problem);
        }
        return problems;
    }

    // Save problems to a file in Documents folder
    public void saveToFile(List<String> problems, String filename) {
        if (problems == null || problems.isEmpty()) {
            System.out.println("No problems to save.");
            return;
        }

        // Ensure Documents folder exists
        String userHome = System.getProperty("user.home");
        String documentsPath = userHome + File.separator + "Documents";
        File docFolder = new File(documentsPath);
        if (!docFolder.exists()) {
            docFolder.mkdirs();
            System.out.println("'Documents' folder created at: " + documentsPath);
        }

        // Replace spaces with underscores
        filename = filename.replace(" ", "_");

        // Ensure .txt extension
        if (!filename.toLowerCase().endsWith(".txt")) {
            filename = filename + ".txt";
        }

        String fullPath = documentsPath + File.separator + filename;

        try (FileWriter writer = new FileWriter(fullPath, true)) { // append mode
            for (String p : problems) {
                writer.write(p + System.lineSeparator());
            }
            System.out.println("Problems saved to " + fullPath);
        } catch (IOException e) {
            System.out.println("Error saving problems: " + e.getMessage());
        }
    }

    // Close scanner
    public void close() {
        scanner.close();
    }

    // Main method
    public static void main(String[] args) {
        FeedbackLogger logger = new FeedbackLogger();
        try {
            System.out.println("Choose option: 1) Single problem  2) Multiple problems");
            System.out.print("Enter 1 or 2: ");
            String choice = logger.scanner.nextLine().trim();

            List<String> problems = new ArrayList<>();
            if ("1".equals(choice)) {
                String problem = logger.getSingleProblem();
                problems.add(problem);
            } else {
                problems = logger.getMultipleProblems();
            }

            System.out.print("Enter filename to save (default = problems.txt): ");
            String filename = logger.scanner.nextLine().trim();
            if (filename.isEmpty()) {
                filename = "problems.txt";
            }

            logger.saveToFile(problems, filename);
        } finally {
            logger.close();
        }
    }
}