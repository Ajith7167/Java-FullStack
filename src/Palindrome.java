public class Palindrome {
    public static void main(String[] args) {
        int check=21;
        int digit;
        int reversed=0;
        int num=check;
        while (num>0){
            digit=num %10;
            reversed=reversed * 10 +digit;
            num/=10;
        }
        if(reversed==check){
            System.out.println(check + " :is Palindrome");
        }else {
            System.out.println(check +":is not Palindrome");
        }
    }
}
