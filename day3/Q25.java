import java.util.Scanner;

class Q25{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        int original = n;
        int temp = n;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        int sum = 0;
        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;
            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }
            sum = sum + power;
            temp = temp / 10;
        }

        if (sum == original)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
    }
}
