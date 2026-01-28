import java.util.Scanner;

class sca {
    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        System.out.print("ENTER 1st number: ");
        int x = obj.nextInt();

        System.out.print("ENTER 2nd number: ");
        int y = obj.nextInt();

        System.out.println("SUM: " + (x + y));

        obj.close();
    }
}
