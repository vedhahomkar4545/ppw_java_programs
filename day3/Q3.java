import java.util.Scanner;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a character to print characters from that character to z");
        char ch = sc.next().charAt(0);
        while (ch<= 'z') {
            System.out.println(ch);
            ch++;
        }
    }
    
}
