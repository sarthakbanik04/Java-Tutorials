public class ArrayExceptionDemo {
    public static void main(String[] args) {
        int[] scores = {80, 90, 85}; // Valid indices are 0, 1, and 2
        try {
            System.out.println("Fourth score: " + scores[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index accessed.");
            System.out.println("Exception details: " + e.getMessage());
        } finally {
            System.out.println("Array length is: " + scores.length);
        }
    }
}
