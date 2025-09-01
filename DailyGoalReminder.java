import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class DailyGoalReminder {
    private static ArrayList<String> goals = new ArrayList<>();
    private static ArrayList<Boolean> completed = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("-------------------------------------------------");
        System.out.println("Welcome to Daily Goal Reminder!");
        System.out.println("Current Date & Time: " + now.format(formatter));
        System.out.println("-------------------------------------------------");

        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add a new goal");
            System.out.println("2. View today’s goals");
            System.out.println("3. Mark a goal as completed");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addGoal(sc);
                case 2 -> showGoals();
                case 3 -> markGoalCompleted(sc);
                case 4 -> System.out.println("Exiting... Have a productive day!");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }

    private static void addGoal(Scanner sc) {
        System.out.print("Enter your goal: ");
        String goal = sc.nextLine();
        goals.add(goal);
        completed.add(false);
        System.out.println("✅ Goal added successfully!");
    }

    private static void showGoals() {
        if (goals.isEmpty()) {
            System.out.println("No goals added yet!");
            return;
        }
        System.out.println("\nToday’s Goals:");
        for (int i = 0; i < goals.size(); i++) {
            String status = completed.get(i) ? "✓ Completed" : "Pending";
            System.out.println((i + 1) + ". " + goals.get(i) + " [" + status + "]");
        }
    }

    private static void markGoalCompleted(Scanner sc) {
        if (goals.isEmpty()) {
            System.out.println("No goals to mark!");
            return;
        }
        showGoals();
        System.out.print("Enter goal number to mark as completed: ");
        int index = sc.nextInt() - 1;
        if (index >= 0 && index < goals.size()) {
            completed.set(index, true);
            System.out.println("🎉 Goal marked as completed!");
        } else {
            System.out.println("Invalid goal number!");
        }
    }
}
