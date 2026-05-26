import java.util.Scanner;

public class Q9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no whose you want table ");
        int i=1;
        int n= sc.nextInt();
        while (i <= 10) {
            System.out.println(n + "x" + i + "=" + (n * i));
            i++;
        }
    
}
}
