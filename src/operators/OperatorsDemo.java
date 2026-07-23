package operators;

// Demonstrates arithmetic, relational, and logical operators.
public class OperatorsDemo {

    public static void main(String[] args) {
        int a = 15, b = 4;

        // ---- Arithmetic operators ----
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));   // integer division
        System.out.println("a % b = " + (a % b));   // remainder
        int c = a;
        c++;                                          // increment
        System.out.println("c++ -> " + c);
        c--;                                           // decrement
        System.out.println("c-- -> " + c);

        // ---- Relational operators ----
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= 15: " + (a >= 15));
        System.out.println("a <= 4 : " + (a <= 4));

        // ---- Logical operators ----
        boolean isAdult = true;
        boolean hasLicense = false;
        System.out.println("AND (&&): " + (isAdult && hasLicense));
        System.out.println("OR  (||): " + (isAdult || hasLicense));
        System.out.println("NOT (!) : " + (!isAdult));

        // Combined example: eligible only if adult AND (has license OR is accompanied)
        boolean accompaniedByAdult = true;
        boolean eligibleToDrive = isAdult && (hasLicense || accompaniedByAdult);
        System.out.println("eligibleToDrive: " + eligibleToDrive);
    }
}
