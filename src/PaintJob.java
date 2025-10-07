public class PaintJob {
    public static void main(String[] args) {
        // Test all provided examples
        System.out.println("=== Testing Method 1 (4 parameters) ===");
        System.out.println("getBucketCount(-3.4, 2.1, 1.5, 2) = " + getBucketCount(-3.4, 2.1, 1.5, 2)); // Expected: -1
        System.out.println("getBucketCount(3.4, 2.1, 1.5, 2) = " + getBucketCount(3.4, 2.1, 1.5, 2)); // Expected: 3
        System.out.println("getBucketCount(2.75, 3.25, 2.5, 1) = " + getBucketCount(2.75, 3.25, 2.5, 1)); // Expected: 3
        
        System.out.println("\n=== Testing Method 2 (3 parameters) ===");
        System.out.println("getBucketCount(-3.4, 2.1, 1.5) = " + getBucketCount(-3.4, 2.1, 1.5)); // Expected: -1
        System.out.println("getBucketCount(3.4, 2.1, 1.5) = " + getBucketCount(3.4, 2.1, 1.5)); // Expected: 5
        System.out.println("getBucketCount(7.25, 4.3, 2.35) = " + getBucketCount(7.25, 4.3, 2.35)); // Expected: 14
        
        System.out.println("\n=== Testing Method 3 (2 parameters) ===");
        System.out.println("getBucketCount(3.4, 1.5) = " + getBucketCount(3.4, 1.5)); // Expected: 3
        System.out.println("getBucketCount(6.26, 2.2) = " + getBucketCount(6.26, 2.2)); // Expected: 3
        System.out.println("getBucketCount(3.26, 0.75) = " + getBucketCount(3.26, 0.75)); // Expected: 5
        
        // Additional edge case tests
        System.out.println("\n=== Testing Edge Cases ===");
        System.out.println("getBucketCount(0, 2.1, 1.5, 2) = " + getBucketCount(0, 2.1, 1.5, 2)); // Expected: -1
        System.out.println("getBucketCount(3.4, 0, 1.5, 2) = " + getBucketCount(3.4, 0, 1.5, 2)); // Expected: -1
        System.out.println("getBucketCount(3.4, 2.1, 0, 2) = " + getBucketCount(3.4, 2.1, 0, 2)); // Expected: -1
        System.out.println("getBucketCount(3.4, 2.1, 1.5, -1) = " + getBucketCount(3.4, 2.1, 1.5, -1)); // Expected: -1
    }

    public static int getBucketCount(double area , double areaPerBucket){
        if(area <= 0 || areaPerBucket <= 0){
            return -1;
        }
        return (int) Math.ceil(area / areaPerBucket);
    }
    public static int getBucketCount(double width, double height, double areaPerBucket){
        double area = width * height;
        return getBucketCount(area, areaPerBucket);
    }

    public static int getBucketCount(double width, double height, double areaPerBucket, int extraBuckets){
        if (extraBuckets < 0) {
            return -1;
        }
        int totalBucketNeeded = getBucketCount(width , height , areaPerBucket);
        if(totalBucketNeeded < 0 ){
            return -1;
        } else if(extraBuckets >= totalBucketNeeded){
            return 0;
        }

        return totalBucketNeeded - extraBuckets;
    }


}
