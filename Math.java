import java.util.Scanner;

class Math{
    static int square(int n) {
        return n * n;
    }
    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact* i;
        }
        return fact;
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = s.nextInt();

        System.out.println("Square of number: " + square(num));
        System.out.println("Factorial of number: " + factorial(num));

        s.close();
    }
}
