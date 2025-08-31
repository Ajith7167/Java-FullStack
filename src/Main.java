import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num=sc.nextInt();
        if(num<0){
            System.out.println("Value is the negative number");
        }
        else if(num>0){
            System.out.println("Value is positive number");
        }
        else{
            System.out.println("value is zero");
        }
    }
}