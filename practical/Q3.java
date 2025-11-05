import java.util.Scanner;

// public class ArithmeticOperations {
public class Q3 {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero!");
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter two number: ");
        double num1 = scanner.nextDouble(),num2 = scanner.nextDouble();

        System.out.println("Addition: " + add(num1, num2));
        System.out.println("Subtraction: " + subtract(num1, num2));
        System.out.println("Multiplication: " + multiply(num1, num2));
        System.out.println("Division: " + divide(num1, num2));

        scanner.close();
    }
}




// import java.util.Scanner;

// public class ArithmeticOps {
//     static double add(double a, double b) { return a + b; }
//     static double sub(double a, double b) { return a - b; }
//     static double mul(double a, double b) { return a * b; }
//     static double div(double a, double b) { return b != 0 ? a / b : Double.NaN; }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter two numbers: ");
//         double x = sc.nextDouble(), y = sc.nextDouble();
//         System.out.printf("Add: %.2f\nSub: %.2f\nMul: %.2f\nDiv: %.2f\n", add(x,y), sub(x,y), mul(x,y), div(x,y));
//         sc.close();
//     }
// }
