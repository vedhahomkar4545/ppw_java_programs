
import java.util.Scanner;

public class fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c, d, e,total;
        double percentage;
        System.out.println("enter marks of five sub");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        e = sc.nextInt();
        total = a + b + c + d + e;
        percentage = total / 500;
        System.out.println("the total= "+total);
        System.out.println("the percentage= " + percentage);

        
        


    }
    
}
