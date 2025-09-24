import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Feedback {
    private Scanner scanner;

    public FeedbackInput() {
        scanner = new Scanner(System.in);
    }

    // Capture and validate a single feedback
    public String getUserFeedback() {
        String input;
        while (true) {
            System.out.print("Enter your feedback: ");
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("❌ Feedback cannot be empty. Please try again.");
            } else {
                return input;
            }
        }
    }

    // Capture multiple feedback entries and return as a list
    public List<String> collectMultipleFeedbacks() {
        List<String> feedbackList = new ArrayList<>();
        System.out.println("Enter feedback (type 'exit' to stop):");
        while (true) {
            String feedback = scanner.nextLine().trim();
            if (feedback.equalsIgnoreCase("exit")) {
                System.out.println("🛑 Feedback collection stopped.");
                break;
            }
            if (feedback.isEmpty()) {
                System.out.println("❌ Empty feedback not allowed, try again.");
                continue;
            }
            feedbackList.add(feedback);
            System.out.println("✅ Feedback recorded: " + feedback);
        }
        return feedbackList;
    }

    // Save list of feedbacks to a file (append mode)
    public void saveFeedbackToFile(List<String> feedbackList, String fileName) {
        if (feedbackList == null || feedbackList.isEmpty()) {
            System.out.println("⚠ No feedback to save.");
            return;
        }

        try (FileWriter writer = new FileWriter(fileName, true)) { // true = append
            for (String fb : feedbackList) {
                writer.write(fb);
                writer.write(System.lineSeparator());
            }
            System.out.println("💾 Feedback saved to " + fileName);
        } catch (IOException e) {
            System.out.println("⚠ Error saving feedback: " + e.getMessage());
        }
    }

    // Prompt user for filename, with a default
    public String promptForFilename(String defaultName) {
        System.out.print("Enter filename to save (press Enter for '" + defaultName + "'): ");
        String name = scanner.nextLine().trim();
        return name.isEmpty() ? defaultName : name;
    }

    public void close() {
        scanner.close();
    }

    // Main: choose single or multiple, then save
    public static void main(String[] args) {
        FeedbackInput fi = new FeedbackInput();
        try {
            System.out.println("Choose option: 1) Single feedback  2) Multiple feedbacks");
            System.out.print("Enter 1 or 2: ");
            String choice = fi.scanner.nextLine().trim(); // allowed here since we're inside the same class

            List<String> toSave = new ArrayList<>();
            if ("1".equals(choice)) {
                String fb = fi.getUserFeedback();
                toSave.add(fb);
            } else {
                toSave = fi.collectMultipleFeedbacks();
            }

            String filename = fi.promptForFilename("feedback.txt");
            fi.saveFeedbackToFile(toSave, filename);
        } finally {
            fi.close();
        }
    }
}