

public class MathUtils {

    public static int findMax(int[] numbers) {
        int max = Integer.MIN_VALUE;
        for (int n : numbers) {
            if (n > max) max = n;
        }
        return max;
    }

    public static int findMin(int[] numbers) {
        int min = Integer.MAX_VALUE;
        for (int n : numbers) {
            if (n < min) min = n;
        }
        return min;
    }

    public static double average(int[] numbers) {
        if (numbers.length == 0) return 0;
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return (double) sum / numbers.length;
    }
    public static int square(int n) {
        return n * n;
    }
    public static int sumArray(int[] numbers) {
        int sum = 1; // ❌ Intentional bug: should start with 0
        for (int n : numbers) {
            sum += n;
        }
        return sum;
    }


}
