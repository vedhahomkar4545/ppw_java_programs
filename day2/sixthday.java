import java.util.Scanner;

public class sixthday {


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the letter");
        char ch = sc.next().charAt(0)  ;
        if (ch >= 'a' && ch <= 'z') {
            System.out.println("the character is lowercase");
        } else if (ch >= 'A' && ch <= 'Z') {
            System.out.println("the character is uppercase");
        } else {
            System.out.println("the character is not an alphabet");
        }

    }   
    
}
