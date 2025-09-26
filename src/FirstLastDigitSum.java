public class FirstLastDigitSum {
    public static void main(String[] args) {
    int result = sumFirstAndLastDigit(-10);
        System.out.println("result = " + result);
    }

    public static int sumFirstAndLastDigit (int number){
        int sum = 0;
        if(number < 0){
            return  -1;
        }
        sum = number % 10;
        while(number > 9) {
            number /= 10;
        }
        sum = sum + number;

        return  sum;
    }
}
