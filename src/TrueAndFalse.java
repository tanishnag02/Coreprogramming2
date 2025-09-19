public class SpringSeason {

    // Method to check if the given month and day is in spring season
    public static boolean isSpringSeason(int month, int day) {
        // Spring season ranges from March 20 (3/20) to June 20 (6/20)
        if (month < 3 || month > 6) {
            return false; // before March or after June means not spring
        }
        if (month == 3 && day < 20) {
            return false; // before March 20
        }
        if (month == 6 && day > 20) {
            return false; // after June 20
        }
        return true; // all other days in between are spring
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Please provide month and day as command line arguments.");
            return;
        }

        // Parse month and day from command line
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check and print result
        if (isSpringSeason(month, day)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
