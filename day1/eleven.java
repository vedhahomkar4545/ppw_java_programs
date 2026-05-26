import java.util.Scanner;

public class eleven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, sq, sum = 0;
        System.out.println("enter no");
        n = sc.nextInt();//9
        sq = n * n;//81

        while (sq > 0) {
            int rem = sq % 10;
            sq = sq / 10;
            sum = sum + rem;

        }
        if (sum == n)
            System.out.println("neno no");
        else
            System.out.println("not neon");

    }
    sc.close();
}

