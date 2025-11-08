
public class Main {

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        int[] numbers = {4, 8, 2, 10, 6};

        System.out.println("---- Calculator Demo ----");
        System.out.println("Add: " + calc.add(10, 5));
        System.out.println("Subtract: " + calc.subtract(10, 5));
        System.out.println("Multiply: " + calc.multiply(10, 5));
        System.out.println("Divide: " + calc.divide(10, 2));

        System.out.println("\n---- Math Utils Demo ----");
        System.out.println("Max: " + MathUtils.findMax(numbers));
        System.out.println("Min: " + MathUtils.findMin(numbers));
        System.out.println("Average: " + MathUtils.average(numbers));
    }
}
