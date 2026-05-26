import java.util.Scanner;

class elevenday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        String grade = (marks >= 90) ? "A" : (marks >= 80) ? "B" : (marks >= 70) ? "C" : "F";
        System.out.println("Grade = " + grade);
    }
}
