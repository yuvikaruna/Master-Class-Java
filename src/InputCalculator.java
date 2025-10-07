import java.util.Scanner;

public class InputCalculator {
    public static void main(String[] args) {
        inputThenPrintSumAndAverage();
    }

    public static void inputThenPrintSumAndAverage(){
        int sum  = 0;
        long avg = 0;
        int counter = 0;
        Scanner scanner = new Scanner(System.in);
        do{
            String input =  scanner.nextLine();
            try {
                int a = Integer.parseInt(input);
                sum += a;
                counter++;
            } catch (NumberFormatException e){
                break;
            }

        } while(true);
        if(counter > 0){
            avg  = Math.round((double) sum / counter);
        }
        System.out.println("SUM = " + sum + " AVG = " +  avg);
        scanner.close();
    }
}
