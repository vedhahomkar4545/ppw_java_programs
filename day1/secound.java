
import java.util.Scanner;

public class secound {
    public static void main(String[] args) {
        System.out.println("begined");
        Scanner sc = new Scanner(System.in);
        int i;
        float f;
        double d;
        char c;
        boolean b;
        System.out.println("enter int:");
        i = sc.nextInt();
        System.out.println("enter float");
        f = sc.nextFloat();
        System.out.println("enter double");
        d = sc.nextDouble();
        System.out.println("enter char");
        c = sc.next().charAt(0);
        System.out.println("enter boolean");
        b = sc.nextBoolean();
        System.out.println("Int="+i);
        System.out.println("float=" + f);
        System.out.println("char=" + c);
        System.out.println("double=" + d);
        System.out.println("bollean=" + b);
    }
}


    

