package strings;

// StringBuilder is MUTABLE - methods change the same object in place
// instead of creating a new one each time. Much faster for heavy
// string editing/concatenation than String.
public class StringBuilderDemo {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");                 // Hello World
        System.out.println("append()      : " + sb);

        sb.insert(5, ",");                   // Hello, World
        System.out.println("insert()      : " + sb);

        sb.replace(7, 12, "Java");           // Hello, Java
        System.out.println("replace()     : " + sb);

        System.out.println("charAt(0)     : " + sb.charAt(0));
        sb.setCharAt(0, 'J');                // Jello, Java
        System.out.println("setCharAt()   : " + sb);

        System.out.println("substring(0,5): " + sb.substring(0, 5));

        sb.deleteCharAt(5);                  // remove the comma
        System.out.println("deleteCharAt(): " + sb);

        sb.delete(0, 6);                     // delete "Jello " range
        System.out.println("delete()      : " + sb);

        sb.reverse();
        System.out.println("reverse()     : " + sb);

        String finalResult = sb.toString();  // convert back to immutable String
        System.out.println("toString()    : " + finalResult);

        // Same object is mutated throughout - identity never changes
        StringBuilder proof = new StringBuilder("A");
        StringBuilder sameRef = proof;
        proof.append("B").append("C");
        System.out.println("sameRef reflects mutation: " + sameRef); // ABC
    }
}
