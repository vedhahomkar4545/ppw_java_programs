import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a no to find the sum of digits in that no");
        int n = sc.nextInt();
        int sum = 0;
        while (n > 0) {
            int digit = n % 10; 
            sum=sum+ digit; 
            n = n / 10; 
        }
        System.out.println("the sum of digits in the no is " + sum);
    }
    
}
