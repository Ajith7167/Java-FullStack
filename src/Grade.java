import java.util.*;
public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter:");
        int n = sc.nextInt();
        if (n > 100) {
            System.out.println("above 100 not allowed");
        } else {
            if (n >= 90) {
                System.out.println("a grade");
            } else if (n >= 80) {
                System.out.println("b grade");

            } else if (n >= 70) {
                System.out.println("c grade");
            } else if (n >= 60) {
                System.out.println("d grade");
            } else if (n >= 50) {
                System.out.println("e grade");
            } else {
                System.out.println("f grade");
            }
        }
    }
}