import java.util.Scanner;

class OddArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int size = s.nextInt();

        int numbers[] = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = s.nextInt();
        }

        System.out.println("Odd numbers in the array:");

        for (int i = 0; i < size; i++) {
            if (numbers[i] % 2 != 0) {
                System.out.println(numbers[i]);
            }
        }

        s.close();
    }
}
