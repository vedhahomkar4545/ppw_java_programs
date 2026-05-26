import java.util.Scanner;
public class thirteenday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Years of service and salary.");
        int years = sc.nextInt();
        int salary = sc.nextInt();
        if (years > 5) {
            double bonus = salary * 0.05;
            System.out.println("Bonus: " + bonus);
        } else {
            System.out.println("No bonus.");
        }
    }
}
