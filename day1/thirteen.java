import java.util.Scanner;

public class thirteen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("enter number");
        n = sc.nextInt();
        if(n% 2==0)
            System.out.println("even");
        else
            System.out.println("odd");
            
        
    }
    
}
