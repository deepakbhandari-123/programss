import java.util.Scanner;

class SumArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int size = s.nextInt();

        int numbers[] = new int[size];

       
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = s.nextInt();
        }

        int sum = 0;

        for (int i = 0; i < size; i++) {
            sum += numbers[i];
        }

        System.out.println("Sum of all numbers in array: " + sum);

        s.close();
    }
}
