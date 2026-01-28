import java.util.Scanner;

class MaxArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int size = s.nextInt();

        int numbers[] = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = s.nextInt();
        }

        int max = numbers[0]; // Assume first element is max

        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Maximum number in array: " + max);

        s.close();
    }
}
