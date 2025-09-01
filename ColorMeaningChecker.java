import java.util.Scanner;

public class ColorMeaningChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("\nEnter a color name: ");
            String color = sc.nextLine().trim().toLowerCase();

            String meaning = switch (color) {
                case "red" -> "Passion, Energy, Confidence";
                case "blue" -> "Calmness, Trust, Intelligence";
                case "green" -> "Growth, Balance, Harmony";
                case "yellow" -> "Happiness, Optimism, Creativity";
                case "black" -> "Power, Mystery, Elegance";
                case "white" -> "Purity, Simplicity, Peace";
                case "orange" -> "Enthusiasm, Warmth, Adventure";
                case "purple" -> "Royalty, Wisdom, Spirituality";
                case "pink" -> "Love, Kindness, Compassion";
                default -> "Sorry, meaning not found for this color.";
            };

            System.out.println("Meaning: " + meaning);

            System.out.print("Do you want to check another color? (yes/no): ");
            choice = sc.nextLine().trim().toLowerCase();
        } while (choice.equals("yes"));

        System.out.println("Goodbye! Stay colorful 🌈");
        sc.close();
    }
}
