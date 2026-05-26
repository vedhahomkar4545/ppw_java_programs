import java.util.Scanner;

public class sixth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float p, r, t, si;
        System.out.println("enter principle");
        p = sc.nextFloat();
        System.out.println("enter rate");
        r = sc.nextFloat();
        System.out.println("enter time ");
        t = sc.nextFloat();
        si = (p * r * t / 100);
        System.out.println("simple interest is="+si);

    }
    
}
