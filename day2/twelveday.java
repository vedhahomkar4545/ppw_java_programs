import java.util.Scanner;

public class twelveday {
    public static void main(String[] args) {
        System.out.println("Enter the number of amount:");
        Scanner sc = new Scanner(System.in);
        int amt, notes, sum = 0;
        int amount = sc.nextInt();
        if (amount >= 500) {
            notes = amount / 500;
            sum += notes * 500;
            System.out.println("500: " + notes);
        }
        if (amount >= 200) {
            notes = (amount - sum) / 200;
            sum += notes * 200;
            System.out.println("200: " + notes);
        }
        if (amount >= 100) {
            notes = (amount - sum) / 100;
            sum += notes * 100;
            System.out.println("100: " + notes);
        }
        if (amount >= 50) {
            notes = (amount - sum) / 50;
            sum += notes * 50;
            System.out.println("50: " + notes);
        }
        if (amount >= 20) {
            notes = (amount - sum) / 20;
            sum += notes * 20;
            System.out.println("20: " + notes);
        }
        if (amount >= 10) {
            notes = (amount - sum) / 10;
            sum += notes * 10;
            System.out.println("10: " + notes);
        }
        if (amount >= 5) {
            notes = (amount - sum) / 5;
            sum += notes * 5;
            System.out.println("5: " + notes);
        }
        if (amount >= 2) {
            notes = (amount - sum) / 2;
            sum += notes * 2;
            System.out.println("2: " + notes);
        }
        if (amount >= 1) {
            notes = (amount - sum) / 1;
            sum += notes * 1;
            System.out.println("1: " + notes);
        }
        System.out.println("Total amount: " + sum);
        System.out.println("Remaining amount: " + (amount - sum));
    }
}