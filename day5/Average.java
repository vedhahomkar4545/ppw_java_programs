package ppwji.day5;

import java.util.Scanner;

public class Average {
    int arr[] = new int[5];

    public void average() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter numbers to find average");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        double average = sum / arr.length;
        System.out.println("average is" + average);
        sc.close();
    }

    public static void main(String[] args) {
        Average a = new Average();
        a.average();
    }

}