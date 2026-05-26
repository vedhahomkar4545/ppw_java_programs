package ppwji.day4;
import com.sun.source.doctree.SummaryTree;
import java.util.Scanner;
public class SQ2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int sum = 0;
        System.out.println("enter the size of array");
        int n = sc.nextInt();
        System.out.println("enter the elements of array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];

        }
        System.out.println("the sum of array is " + sum);

    
    }
    
}
