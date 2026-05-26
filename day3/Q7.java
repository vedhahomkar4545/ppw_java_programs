import java.util.Scanner;
public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no till you want the sum of  even no ");
        int i = 2;

        int sum = 0;
        int n = sc.nextInt();
        while (i<=n) {
                sum = sum + i;
                i = i + 2;
            }
        System.out.println("the sum of even nos is " + sum);
        
    }
    
}
