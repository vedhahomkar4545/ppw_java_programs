import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[100];
        int i;
        System.out.println("enter the size of array");
        int n = sc.nextInt();
        System.out.println("enter the elements of array");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (i = 0; i < n; i++) {

            System.out.println(arr[i] + " ");
        }
    }
}

