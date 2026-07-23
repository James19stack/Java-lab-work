package controlflow;

public class BreakContinueDemo {
    public static void main(String[] args) {
        // ---- break: exits the loop entirely ----
        System.out.println("break example (stop at 4):");
        for (int i = 1; i <= 10; i++) {
            if (i == 4) {
                break;
            }
            System.out.println("  i = " + i);
        }

        // ---- continue: skips to the next iteration ----
        System.out.println("continue example (skip even numbers):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.println("  odd i = " + i);
        }

        // ---- labeled break to exit a nested loop ----
        System.out.println("labeled break example:");
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break outer;
                }
                System.out.println("  i=" + i + " j=" + j);
            }
        }
    }
}
