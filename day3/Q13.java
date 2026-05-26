import java.util.Scanner;

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a no to find the reverse of that no");
        int n = sc.nextInt();
        int reverse = 0;
        while (n > 0) {
            int digit = n % 10; 
            reverse = reverse * 10 + digit; 
            n = n / 10; 
        }
        System.out.println("the reverse of the no is " + reverse);
    }
    
}
