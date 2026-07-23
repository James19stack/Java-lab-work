package exceptions;

public class TryCatchFinallyDemo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        // ---- basic try/catch/finally ----
        try {
            System.out.println(numbers[5]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("This always runs, error or not.");
        }

        // ---- multiple catch blocks ----
        try {
            int result = 10 / 0; // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Math error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Some other error: " + e.getMessage());
        } finally {
            System.out.println("Cleanup after division attempt.");
        }

        // ---- try-with-resources note: see io package for a real example ----
        System.out.println("Program continues normally after handled exceptions.");
    }
}
