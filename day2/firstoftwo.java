import java.util.Scanner;

public class firstoftwo {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int rev = (num % 10) * 100 + ((num / 10) % 10) * 10 + (num / 100);
        System.out.println("reverse of the number is " + rev);

    }
}