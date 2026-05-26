import java.util.Scanner;

class Q23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        boolean duck = false;
        for (int i = 1; i < num.length(); i++) {
            if (num.charAt(i) == '0') {
                duck = true;
                break;
            }
        }
        if (duck)
            System.out.println("Duck Number");
        else
            System.out.println("Not Duck Number");
    }
}