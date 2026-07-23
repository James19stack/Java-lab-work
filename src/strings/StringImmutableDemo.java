package strings;

// Strings in Java are IMMUTABLE - every "modifying" method actually
// returns a brand new String object; the original never changes.
public class StringImmutableDemo {

    public static void main(String[] args) {
        String s1 = "Hello World";
        String s2 = "hello world";

        System.out.println("length()      : " + s1.length());
        System.out.println("toUpperCase() : " + s1.toUpperCase());
        System.out.println("toLowerCase() : " + s1.toLowerCase());
        System.out.println("indexOf('W')  : " + s1.indexOf('W'));
        System.out.println("charAt(1)     : " + s1.charAt(1));
        System.out.println("trim()        : '" + "   padded   ".trim() + "'");
        System.out.println("concat()      : " + s1.concat("!!!"));
        System.out.println("substring(6)  : " + s1.substring(6));
        System.out.println("substring(0,5): " + s1.substring(0, 5));
        System.out.println("split(' ')    : " + java.util.Arrays.toString(s1.split(" ")));
        System.out.println("equals()      : " + s1.equals(s2));
        System.out.println("equalsIgnoreCase(): " + s1.equalsIgnoreCase(s2));
        System.out.println("contains()    : " + s1.contains("World"));
        System.out.println("replace()     : " + s1.replace("World", "Java"));

        // Proof of immutability: s1 itself never changes
        s1.toUpperCase();
        System.out.println("s1 unchanged after toUpperCase(): " + s1);

        // String pool behaviour
        String a = "test";
        String b = "test";
        String c = new String("test");
        System.out.println("a == b (pool)      : " + (a == b));      // true
        System.out.println("a == c (new String): " + (a == c));      // false
        System.out.println("a.equals(c)        : " + a.equals(c));   // true
    }
}
