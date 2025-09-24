import java.util.Scanner;

public class FeedbackInput {
    private Scanner scanner = new Scanner(System.in);

    
    public String getUserFeedback() {
        String input = "";
        while (true) {
            System.out.print("Enter your feedback: ");
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(" Feedback cannot be empty. Try again.");
            } else {
                return input; 
            }
        }
    }
    public static void main(String[] args) {
        FeedbackInput feedbackInput = new FeedbackInput();
        String feedback = feedbackInput.getUserFeedback();
        System.out.println(" Feedback recorded: " + feedback);
    }
}
