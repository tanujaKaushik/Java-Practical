public class Q5 {
// public class UniqueStringDemo {
    public static void main(String[] args) {
        // Unique and quirky strings
        String str1 = "Java";
        String str2 = "Java";
        String str3 = new String("Java");

        System.out.println("== Comparison:");
        System.out.println("str1 == str2: " + (str1 == str2)); // true
        System.out.println("str1 == str3: " + (str1 == str3)); // false

        System.out.println("\n.equals() Comparison:");
        System.out.println("str1.equals(str2): " + str1.equals(str2)); // true
        System.out.println("str1.equals(str3): " + str1.equals(str3)); // true

        // Immutability test
        System.out.println("\nImmutability test:");
        System.out.println(" Before modification: str1 = " + str1);
        str1.concat("program"); // no change
        System.out.println(" After concat (no assignment): str1 = " + str1);
        str1 = str1.concat("program");
        System.out.println(" After concat (with assignment): str1 = " + str1);

        // Mutable StringBuilder
        StringBuilder sb = new StringBuilder("Computer");
        System.out.println("\nMutable StringBuilder:");
        System.out.println(" Before append: sb = " + sb);
        sb.append("Science");
        System.out.println(" After append: sb = " + sb);
    }
}
