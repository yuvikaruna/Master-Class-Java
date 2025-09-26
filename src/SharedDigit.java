public class SharedDigit {
    public static void main(String[] args) {
        boolean result = hasSharedDigit(15, 55);
        System.out.println("result = " + result);
    }

    public static boolean hasSharedDigit(int first, int second){
        if(first > 9 && first < 100 && second > 9 && second < 100 ){
            int first_a = first % 10;
            int first_b = first / 10;
            int second_a = second % 10;
            int second_b = second / 10;

            boolean firstShared = first_a == second_a || first_a == second_b;
            boolean secondShared = first_b == second_a || first_b == second_b;

            return  firstShared || secondShared;
        } else {
            return  false;
        }
    }
}
