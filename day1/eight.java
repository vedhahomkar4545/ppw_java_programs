import java.util.Scanner;

public class eight {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a, b;
        System.out.println("enter firstt number ");
        a = sc.nextInt();
        System.out.println("enter secound number");
        b = sc.nextInt();
        a= a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swapping a= " + a);
        System.out.println("after swapping b= " + b);
    }
    
}
