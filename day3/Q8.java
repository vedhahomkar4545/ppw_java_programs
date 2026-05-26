import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no till you want the sum of odd no ");
        int i = 1;
        int sum = 0;
        int n= sc.nextInt();
        while (i <= n) {

            sum = sum + n;
            i = i + 2;
        }
        System.out.println("the sum of odd no" + sum);

    }
}