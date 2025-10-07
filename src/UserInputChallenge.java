import java.util.Scanner;

public class UserInputChallenge {
    public static void main(String[] args) {
        userInputChallenge();
    }

    public static void userInputChallenge(){
        int minNumber  = 0;
        int maxNumber  = 0;
        boolean shouldContinue = true;
        Scanner scanner = new Scanner(System.in);
        do{
            System.out.println("Enter any Number to Continue or any Character to Quit");
            String input =  scanner.nextLine();
            try {
               int a = Integer.parseInt(input);
                if (a < minNumber) {
                    minNumber = a;
                }

                if (a > maxNumber) {
                    maxNumber = a;
                }

            } catch (NumberFormatException e){
                shouldContinue = false;
            }

        } while(shouldContinue);
        System.out.println("maxNumber = " + maxNumber);
        System.out.println("minNumber = " + minNumber);
    }
}
