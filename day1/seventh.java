import java.util.Scanner;

public class seventh {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a, b,temp;
        System.out.println("enter firstt number ");
        a = sc.nextInt();
        System.out.println("enter secound number");
        b = sc.nextInt();
        temp = a;
        a = b;
        b = temp;
        System.out.println("after swapping a= " + a);
        System.out.println("after swapping b= " + b);
    }
    
}
