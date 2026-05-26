import java.util.Scanner;
public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no till you want the sum of natural nos ");
        int n=1;
        int sum = 0;
        int i = sc.nextInt();
        while (n <= i) {
            sum = sum + n;
            n++;
        }

        System.out.println("the sum of natural nos is " + sum);
    }
    
}
