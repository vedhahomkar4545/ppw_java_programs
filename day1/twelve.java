
import java.util.Scanner;

public class twelve {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch;
        System.out.println("enter Alphabate");
        ch = sc.next().charAt(0);
        if(ch>='a'&& ch<='z')
            ch = (char) (ch - 32);
        else if(ch>='A'&& ch<='Z')
            ch = (char) (ch +32);
        System.out.println("toggled case="+ch);

            }
    
}
