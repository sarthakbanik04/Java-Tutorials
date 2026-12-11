public class DivisionExceptionDemo {
    public static void main(String[] args) {
        int numerator = 20;
        int denominator = 0;
        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
            System.out.println("Exception details: " + e.getMessage());
        } finally {
            System.out.println("Execution completed.");
        }
    }
}
