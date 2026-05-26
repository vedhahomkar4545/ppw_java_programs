import java.util.Scanner;

class Q18 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int last = n % 10;
        while (n >= 10) {
            n /= 10;
        }
        int first = n;

        System.out.println("First Digit = " + first);
        System.out.println("Last Digit = " + last);
    }
}