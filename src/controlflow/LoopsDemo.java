package controlflow;

public class LoopsDemo {
    public static void main(String[] args) {
        // ---- for loop ----
        System.out.println("for loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("  i = " + i);
        }

        // ---- enhanced for-each loop ----
        System.out.println("for-each loop:");
        String[] fruits = {"Mango", "Passion", "Banana"};
        for (String fruit : fruits) {
            System.out.println("  fruit = " + fruit);
        }

        // ---- while loop ----
        System.out.println("while loop:");
        int count = 0;
        while (count < 3) {
            System.out.println("  count = " + count);
            count++;
        }

        // ---- do-while loop (always runs at least once) ----
        System.out.println("do-while loop:");
        int n = 10;
        do {
            System.out.println("  n = " + n);
            n++;
        } while (n < 10); // condition false immediately, but body already ran once
    }
}
