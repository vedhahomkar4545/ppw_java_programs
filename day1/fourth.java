import java.util.Scanner;

public class fourth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        System.out.println("enter fisrt angle");
        a = sc.nextInt();
        System.out.println("enter secound  angle");
        b = sc.nextInt();
        c = 180 - (a + b);
        System.out.println("third angle ="+c);


    }

    
}
