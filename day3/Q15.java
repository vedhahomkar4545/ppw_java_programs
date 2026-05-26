
import com.sun.jdi.Value;
import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value");
        int value = sc.nextInt();
        int i = 0;
        while (i <= 127) {
            System.out.println("the ascii value of " + (char) i + " is " + i);
            i++;
        }



    }
    
    
}
