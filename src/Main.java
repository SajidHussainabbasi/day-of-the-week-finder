import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dayNumber = -1;

        // Keep asking until a valid integer between 1 and 7 is entered
        while (true) {
            System.out.print("Enter a number (1-7) to find the day of the week: ");

            if (scanner.hasNextInt()) {
                dayNumber = scanner.nextInt();

                if (dayNumber >= 1 && dayNumber <= 7) {
                    break; // valid input, exit loop
                } else {
                    System.out.println("Invalid number! Please enter a number between 1 and 7.");
                }
            } else {
                System.out.println("Invalid input! Please enter an integer.");
                scanner.next(); // consume invalid input
            }
        }

        // Now use DayOfWeekFinder
        String day = DayOfWeekFinder.getDay(dayNumber);
        System.out.println("The day is: " + day);

        scanner.close();
    }
}