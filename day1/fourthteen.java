import java.util.Scanner;
public class fourthteen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        System.out.println("enter sides of traingle");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("the sides can form a triangle");
        } else {
            System.out.println("the sides cannot form a triangle");
        }
    }
    
}
