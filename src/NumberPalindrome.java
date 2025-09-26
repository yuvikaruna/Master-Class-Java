public class NumberPalindrome {

    public static void main(String[] args) {
        boolean result = isPalindrome(-11);
    }

    public static boolean isPalindrome(int number){
        int reverse = 0;
        int original = number;

        while(original != 0){
            int digit = original % 10;
            System.out.println("digit -> "+ digit);
            reverse = reverse * 10 + digit;
            System.out.println("reverse -> "+ reverse);
            original /= 10;
            System.out.println("original -> "+ original);
        }

        return reverse == number;
    }
}