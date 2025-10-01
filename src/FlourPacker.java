public class FlourPacker {
    public static void main(String[] args) {
        boolean result = canPack (1, 0, 6);
        System.out.println("result = " + result);
    }
    
    public static final int BIG_VALUE = 5;
    public static final int SMALL_VALUE = 1;
    
    public static boolean canPack(int bigCount, int smallCount, int goal) {
        // 1. DEV THINKING: Handle edge cases first - defensive programming
        if (bigCount < 0 || smallCount < 0 || goal < 0) {
            return false;
        }
        
        // 2. DEV THINKING: Use GREEDY STRATEGY - take as many big bags as possible
        int maxBigBagsToUse = Math.min(bigCount, goal / BIG_VALUE);
        
        // 3. DEV THINKING: Calculate remaining after using optimal big bags
        int remainingGoal = goal - (maxBigBagsToUse * BIG_VALUE);
        
        // 4. DEV THINKING: Can small bags fill the remainder?
        return smallCount >= remainingGoal;
    }
}