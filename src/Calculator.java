public class Calculator {

    static void add(double a , double b){

        System.out.println(a+b);
    }

    static void subtract(double a , double b){

        System.out.println(a-b);
    }

    static void multiply(double a , double b){

        System.out.println(a*b);
    }

    static void division(double a , double b){

        if (b != 0) {
            System.out.println(a/b);
        } else {
            System.out.println("Error: Division by zero is not allowed.");

        }
    }
}
