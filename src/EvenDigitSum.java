public class EvenDigitSum {
    public static void main(String[] args) {
        int result = getEvenDigitSum(-22);
        System.out.println("result = " + result);
    }

    public static int getEvenDigitSum (int number){
        if(number < 0) {
            return -1;
        }
        int sum = 0;
        while (number != 0){
            int value = number % 10;
            if(value % 2 == 0){
                sum += value;
            }
            number /= 10;
        }
        return sum;
    }
}