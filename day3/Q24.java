import java.util.Scanner;

class Q24 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number to check if it is strong number or not");

        int n = sc.nextInt();

        int original = n;
        int sum = 0;

        while (n > 0) {

            int digit = n % 10;

            int fact = 1;

            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }

            sum = sum + fact;

            n = n / 10;
        }

        if (sum == original)
            System.out.println("Strong Number");
        else
            System.out.println("Not Strong Number");
    }
}
