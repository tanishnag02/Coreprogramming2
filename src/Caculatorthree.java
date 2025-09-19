import java.util.Scanner;

public class Caculatorthree {

    public void add(int a, int b) {
        int result = a + b;
        System.out.println("Sum: " + result);
    }

    public void sub(int a, int b) {
        int result = a - b;
        System.out.println("Difference: " + result);
    }

    public void multiply(int a, int b) {
        int result = a * b;
        System.out.println("Product: " + result);
    }

    public void divide(int a, int b) {
        if (b != 0) {
            int result = a / b;
            System.out.println("Quotient: " + result);
        } else {
            System.out.println("Cannot divide by zero!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Caculatorthree calc = new Caculatorthree();

        System.out.print("Enter first value: ");
        int a = sc.nextInt();

        System.out.print("Enter second value: ");
        int b = sc.nextInt();

        calc.add(a, b);
        calc.sub(a, b);
        calc.multiply(a, b);
        calc.divide(a, b);

        sc.close();
    }
}







