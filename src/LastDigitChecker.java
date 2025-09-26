public class LastDigitChecker {
    public static void main(String[] args) {
        boolean result = hasSameLastDigit (41, 22, 71);
        System.out.println("result = " + result);
    }

    public static boolean hasSameLastDigit(int a, int b, int c) {

        boolean isAValid = a > 9 && a < 1001;
        boolean isBValid = b > 9 && b < 1001;
        boolean isCValid = c > 9 && c < 1001;
        if (!isAValid || !isBValid || !isCValid) {
            return false;
        }
        int valA = a % 10;
        int valB = b % 10;
        int valC = c % 10;
        return valA == valB || valA == valC || valB == valC;
    }
    
}
