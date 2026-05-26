
    
import java.util.Scanner;
public class seventeen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter number: ");
        n = sc.nextInt();

        if (n % 5 == 0 && n % 11 == 0)
            System.out.println("Divisible by 5 and 11");
        else
            System.out.println("Not divisible");
    }
}
    

