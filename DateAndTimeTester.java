import java.util.Scanner;

public class DateAndTimeTester {
   
	    public static void main(String[] args) {
	        DateAndTimeTester tester = new DateAndTimeTester();
	        tester.run(); // This will start the input loop
	    }
		public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Enter a date and time (MM/DD hh:mm) and I will determine if it is valid");
            String input = scanner.nextLine();
            if (isValid(input)) {
                System.out.println("The date and time is valid!");
            } else {
                System.out.println("The date and time is not valid");
            }
            System.out.println("Would you like to exit? Type \"quit\" to exit or press [ENTER] to continue");
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye");
                break;
            }
        }
        scanner.close();
    }

    public boolean isValid(String dateTime) {
        String[] parts = dateTime.split(" ");
        if (parts.length != 2) return false;
        String date = parts[0];
        String time = parts[1];
        return isValidDate(date) && isValidTime(time);
    }

    public boolean isValidDate(String date) {
        int month = getMonth(date);
        int day = getDay(date);

        if (month < 1 || month > 12) return false;

        int[] daysInMonth = {
            0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
        };

        return day >= 1 && day <= daysInMonth[month];
    }

    public boolean isValidTime(String time) {
        int hour = getHour(time);
        int minute = getMinute(time);

        return hour >= 1 && hour <= 12 && minute >= 0 && minute <= 59;
    }

    public int getMonth(String date) {
        int slashIndex = date.indexOf('/');
        return Integer.parseInt(date.substring(0, slashIndex));
    }

    public int getDay(String date) {
        int slashIndex = date.indexOf('/');
        return Integer.parseInt(date.substring(slashIndex + 1));
    }

    public int getHour(String time) {
        int colonIndex = time.indexOf(':');
        return Integer.parseInt(time.substring(0, colonIndex));
    }

    public int getMinute(String time) {
        int colonIndex = time.indexOf(':');
        return Integer.parseInt(time.substring(colonIndex + 1));
    }
}


