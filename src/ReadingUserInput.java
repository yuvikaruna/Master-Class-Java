import java.util.Calendar;
import java.util.Scanner;

public class ReadingUserInput {
    public static void main(String[] args) {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);

        try {
            System.out.println(getInputFromConsole(currentYear));
        } catch (NullPointerException e) {
            System.out.println(getInputFromScanner(currentYear));
        }


    }

    public static String getInputFromConsole(int currentYear){

        String dob =  System.console().readLine("What year were you born ? ");
        int age = currentYear - Integer.parseInt(dob);
        return "So you are " + age + " years old";
    }
    public static String getInputFromScanner(int currentYear){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hi, What is your name ? ");
        String name =  scanner.nextLine();
        System.out.println("Welcome " + name);

        System.out.println("What year were you born ? ");
        int age = 0;
        int age_limit = 125;
        do {
            System.out.println("Enter a year of birth >= " + (currentYear - age_limit) + " and  <= " + (currentYear));
            try {
                String dob =  scanner.nextLine();
                age = currentYear - Integer.parseInt(dob);
            } catch (NumberFormatException e) {
                System.out.println("Character Not allowed. Try Again");
            }
        } while (age  < 1 || age >  125);
        return "So you are " + age + " years old";
    }
}
