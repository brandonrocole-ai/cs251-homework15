
import java.util.Scanner;
import edu.uwm.cs251.Rational;

public class FracCalc {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            while (true) {
                System.out.println(
                    "Type a fraction an operation (e.g. '+') and another fraction:"
                );

                if (!input.hasNext()) {
                    break;
                }

                String first = input.next();

                if (!input.hasNext()) {
                    break;
                }

                String operation = input.next();

                if (!input.hasNext()) {
                    break;
                }

                String second = input.next();

                try {
                    Rational a = Rational.fromString(first);
                    Rational b = Rational.fromString(second);
                    Rational result;

                    switch (operation) {

                    case "+":
                        result = a.add(b);
                        break;

                    case "-":
                        result = a.add(b.neg());
                        break;

                    case "*":
                        result = a.mul(b);
                        break;

                    case "/":
                        result = a.mul(b.inv());
                        break;

                    default:
                        System.out.println(
                            "Unknown operation: " + operation
                        );
                        continue;
                    }

                    System.out.println("result is " + result);

                } catch (IllegalArgumentException | ArithmeticException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
}
