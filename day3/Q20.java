import java.util.Scanner;
class Q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        String str = Integer.toString(n);
        char first = str.charAt(0);
        char last = str.charAt(str.length() - 1);
        String middle = str.substring(1, str.length() - 1);
        String result = last + middle + first;
        System.out.println("After Swapping = " + result);
    }
}
