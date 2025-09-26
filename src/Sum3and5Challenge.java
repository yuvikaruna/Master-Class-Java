public class Sum3and5Challenge {
    public static void main(String[] args) {
        int counter = 0;
        int sum = 0;
        for (int i = 1; counter < 5 && i <= 1000; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                sum+=i;
                counter++;
                System.out.println("i = " + i);
            }
        }
        System.out.println("sum = " + sum);
    }

}
