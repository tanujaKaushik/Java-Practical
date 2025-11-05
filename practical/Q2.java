import java.util.*;

// public class WrapperDemo {
public class Q2 {
    public static void main(String[] args) {
        // 1️⃣ Primitive types
        int primitiveInt = 10;
        double primitiveDouble = 5.5;
        char primitiveChar = 'A';
        boolean primitiveBool = true;

        // 2️⃣ Wrapper classes (explicit boxing)
        Integer wrappedInt = Integer.valueOf(primitiveInt);
        Double wrappedDouble = Double.valueOf(primitiveDouble);
        Character wrappedChar = Character.valueOf(primitiveChar);
        Boolean wrappedBool = Boolean.valueOf(primitiveBool);

        // 3️⃣ Autoboxing
        Integer autoBoxedInt = primitiveInt;
        Double autoBoxedDouble = primitiveDouble;

        // 4️⃣ Unboxing
        int unboxedInt = wrappedInt;
        double unboxedDouble = wrappedDouble;

        // 5️⃣ Using wrapper methods
        System.out.println("Max Integer: " + Integer.MAX_VALUE);
        System.out.println("Binary of 10: " + Integer.toBinaryString(10));
        System.out.println("Is digit: " + Character.isDigit('5'));
        System.out.println("Boolean from string: " + Boolean.parseBoolean("true"));

        // 6️⃣ Nullability (only possible with wrappers)
        Integer nullableInt = null;
        if (nullableInt == null) {
            System.out.println("nullableInt is null");
        }

        // 7️⃣ Collections (only work with objects)
        List<Integer> intList = new ArrayList<>();
        intList.add(primitiveInt); // autoboxed
        intList.add(20);
        intList.add(null); // allowed with wrapper

        System.out.println("List of Integers: " + intList);

        // 8️⃣ Comparisons
        Integer a = 100;
        Integer b = 100;
        Integer c = 200;
        Integer d = 200;

        System.out.println("a == b: " + (a == b)); // true (cached values)
        System.out.println("c == d: " + (c == d)); // false (outside cache range)
        System.out.println("c.equals(d): " + c.equals(d)); // true

        // 9️⃣ Conversions
        String str = "123";
        int parsedInt = Integer.parseInt(str);
        double parsedDouble = Double.parseDouble("3.14");

        System.out.println("Parsed int: " + parsedInt);
        System.out.println("Parsed double: " + parsedDouble);

        // 🔟 Wrapper to String and back
        Integer num = 42;
        String numStr = num.toString();
        Integer fromStr = Integer.valueOf(numStr);

        System.out.println("String from Integer: " + numStr);
        System.out.println("Integer from String: " + fromStr);
    }
}
