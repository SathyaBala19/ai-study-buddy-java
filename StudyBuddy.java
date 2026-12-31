import java.util.Scanner;

public class StudyBuddy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hi, I'm your Study Buddy. Type a topic or 'exit' to quit.");

        while(true) {
            System.out.print("You: ");
            String input = scanner.nextLine().trim();

            if(input.isBlank()) {
                continue;
            }

            if(input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("quit")) {
                System.out.println("Buddy: Bye!");
                break;
            }

            String reply = getReply(input);
            System.out.println("Buddy: " + reply);
        }

        scanner.close();
    }

    static String getReply(String userMessage) {
        if(userMessage.toLowerCase().startsWith("quiz")) {
            return "Quiz mode is coming soon!";
        }

        return "Let's learn about " + userMessage + "!";
    }
}