
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean c = true;

        System.out.println("welcome to the calculator");

        while (c) {

            System.out.println("enter first number");
            double a = sc.nextInt();

            System.out.println("enter second number");
            double b = sc.nextInt();

            System.out.print("Enter operator (+, -, *, /): ");
            String operator = sc.next();

            switch (operator) {

                case "+":
                    Calculator.add(a,b);
                    break;

                case "-":
                    Calculator.subtract(a,b);
                    break;

                case "*":
                    Calculator.multiply(a,b);
                    break;

                case "/":
                    Calculator.division(a,b);
                    break;

                default:
                    System.out.println("Error: Invalid operator.");
                    break;
            }
            System.out.print("Do you want to perform another calculation? (yes/no): ");
            String response = sc.next();

            if (response.equalsIgnoreCase("no")) {
                c = false;
                System.out.println("Thank you for using the calculator. Goodbye!");
            }
        }
    }
}
