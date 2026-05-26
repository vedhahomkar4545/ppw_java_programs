import java.util.Scanner;

public class seventhday{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the selling price and cost price");
        int sp=sc.nextInt();
        int cp=sc.nextInt();
        if(sp>cp){
            System.out.println("profit");
        }
        else if(sp<cp)
        {

            System.out.println("loss");
        }
        else
        {
            System.out.println("no profit no loss");
        }
}
}