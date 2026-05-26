import java.util.Scanner;
public class ten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s, h, m, rem;
        System.out.println("enter secounds");
        s = sc.nextInt();
        h = s / 3600;
        rem = s % 3600;
        m = rem/ 3600;
        rem = rem % 3600;
        System.out.println("hours="+h);
        System.out.println("minutes=" + m);
        System.out.println("secounds=" + rem);


    }
    
}
