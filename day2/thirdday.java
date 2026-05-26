import java.util.Scanner;

public class thirdday{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");

        int num = sc.nextInt();

        

        int first = num / 100;
        int last = num % 10;
        int sum= first+ last;
        System.out.println("the sum of  digit is =" + sum);
    
        //
    }
}