package ppwji.day5;

import java.util.Scanner;

public class search {
    int arr[] = new int[5];
    int n;

    public void searching() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to search");

        for (int i = 0; i <= n; i++) {
            arr[i] = sc.nextInt();
        }
        int key = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            if (arr[i] == key) {
                System.out.println("number found at index" + i);
                return;
            }
        }
        System.out.println("number not found");
    }

    public static void main(String[] args) {
        search s = new search();
        s.searching();
    }

}
