public class DayOfWeekFinder {

    // Method to get day name from number
    public static String getDay(int dayNumber) {
        switch (dayNumber) {
            case 1: return "Monday";
            case 2: return "Tuesday";
            case 3: return "Wednesday";
            case 4: return "Thursday";
            case 5: return "Friday";
            case 6: return "Saturday";
            case 7: return "Sunday";
            default: return "Invalid number! Please enter a number between 1 and 7.";
        }
    }
}
