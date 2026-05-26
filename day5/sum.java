package ppwji.day5;

import java.util.Scanner;

public class sum {
    int arr[] = new int[5];
    int sum = 0;

    public void findsum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter numbers to find sum");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("sum is" + sum);
    }

    public static void main(String[] args) {
        sum s = new sum();
        s.findsum();

    }

}
