import java.util.Scanner;

public class secoundday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();
        int num = sc.nextInt();

        System.out.println("enter the number ");

        int first = num / 100;
        int last = num % 10;
        System.out.println("the fisrt digit is =" + first);
        System.out.println("the last digit is =" + last);
        //
    }
}
