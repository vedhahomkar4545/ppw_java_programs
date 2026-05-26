import java.util.Scanner;

class Q19{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");

        int n = sc.nextInt();
        int last = n % 10;
        while (n >= 10) {
            n /= 10;
        }
        int first = n;
        int sum = first + last;
        System.out.println("Sum = " + sum);
    }
}
